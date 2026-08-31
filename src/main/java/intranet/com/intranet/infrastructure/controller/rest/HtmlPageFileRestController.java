package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.application.usecase.files.CreateFile;
import intranet.com.intranet.domain.entity.File;
import intranet.com.intranet.domain.entity.HtmlPageFile;
import intranet.com.intranet.domain.entity.User;
import intranet.com.intranet.infrastructure.repository.HtmlPageFileRepository;
import intranet.com.intranet.infrastructure.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping({"/api/html-page-files", "/api/paginas-html"})
@AllArgsConstructor
public class HtmlPageFileRestController {

    private final HtmlPageFileRepository htmlPageFileRepository;
    private final UserRepository userRepository;
    private final CreateFile createFile;

    @GetMapping
    public ResponseEntity<List<HtmlPageFileResponse>> findAll(Authentication authentication) {
        User currentUser = currentUser(authentication.getName());

        return ResponseEntity.ok(
                htmlPageFileRepository.findAll()
                        .stream()
                        .filter(htmlPageFile -> canAccess(htmlPageFile, currentUser))
                        .map(htmlPageFile -> HtmlPageFileResponse.from(htmlPageFile, isOwner(htmlPageFile, currentUser)))
                        .toList()
        );
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestParam("file") MultipartFile multipartFile,
                                    @RequestParam(value = "name", required = false) String name,
                                    @RequestParam(value = "publicFile", defaultValue = "false") boolean publicFile,
                                    @RequestParam(value = "departmentAccess", defaultValue = "false") boolean departmentAccess,
                                    @RequestParam(value = "allowedUserIds", required = false) List<Integer> allowedUserIds,
                                    Authentication authentication) throws IOException {
        if (multipartFile.isEmpty()) {
            return ResponseEntity.badRequest().body("Informe um arquivo HTML.");
        }

        String originalFileName = multipartFile.getOriginalFilename();
        if (!isHtmlFile(originalFileName)) {
            return ResponseEntity.badRequest().body("Envie apenas arquivos .html ou .htm.");
        }

        String displayName = hasText(name) ? name.trim() : fallbackFileName(originalFileName);
        File newFile = new File(displayName, originalFileName, "text/html", multipartFile.getSize());
        File persistedFile = createFile.execute(multipartFile, newFile);

        HtmlPageFile htmlPageFile = new HtmlPageFile();
        htmlPageFile.setName(displayName);
        htmlPageFile.setFile(persistedFile);
        htmlPageFile.setCreatedAt(LocalDateTime.now());
        htmlPageFile.setPublicFile(publicFile);
        htmlPageFile.setDepartmentAccess(departmentAccess);
        htmlPageFile.setAllowedUsers(resolveAllowedUsers(allowedUserIds));
        htmlPageFile.setUploadedBy(currentUser(authentication.getName()));

        HtmlPageFile savedHtmlPageFile = htmlPageFileRepository.save(htmlPageFile);
        return ResponseEntity.ok(HtmlPageFileResponse.from(savedHtmlPageFile, true));
    }

    @PutMapping("/{id}/permissions")
    public ResponseEntity<HtmlPageFileResponse> updatePermissions(@PathVariable Integer id,
                                                                  @RequestBody HtmlPageFilePermissionRequest request,
                                                                  Authentication authentication) {
        User currentUser = currentUser(authentication.getName());
        HtmlPageFile htmlPageFile = htmlPageFileRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pagina HTML nao encontrada."));

        requireOwner(htmlPageFile, currentUser);

        htmlPageFile.setPublicFile(request.isPublicFile());
        htmlPageFile.setDepartmentAccess(request.isDepartmentAccess());
        htmlPageFile.setAllowedUsers(resolveAllowedUsers(request.getAllowedUserIds()));

        return ResponseEntity.ok(HtmlPageFileResponse.from(htmlPageFileRepository.save(htmlPageFile), true));
    }

    @GetMapping("/{id}/view")
    public ResponseEntity<Resource> view(@PathVariable Integer id,
                                         Authentication authentication) throws Exception {
        User currentUser = currentUser(authentication.getName());
        HtmlPageFile htmlPageFile = htmlPageFileRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pagina HTML nao encontrada."));

        requireAccess(htmlPageFile, currentUser);

        File file = htmlPageFile.getFile();
        Path path = Paths.get(file.getFilePath());
        Resource resource = new UrlResource(path.toUri());

        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + file.getOriginalFileName() + "\"")
                .body(resource);
    }

    private boolean isHtmlFile(String originalFileName) {
        String fileName = originalFileName == null ? "" : originalFileName.toLowerCase();
        return fileName.endsWith(".html") || fileName.endsWith(".htm");
    }

    private boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    private String fallbackFileName(String originalFileName) {
        return hasText(originalFileName) ? originalFileName : "pagina.html";
    }

    private User currentUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario nao encontrado"));
    }

    private List<User> resolveAllowedUsers(List<Integer> allowedUserIds) {
        if (allowedUserIds == null) {
            return List.of();
        }

        return allowedUserIds.stream()
                .map(userId -> userRepository.findById(userId)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario nao encontrado")))
                .toList();
    }

    private void requireAccess(HtmlPageFile htmlPageFile, User currentUser) {
        if (!canAccess(htmlPageFile, currentUser)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Voce nao tem permissao para acessar esta pagina HTML.");
        }
    }

    private void requireOwner(HtmlPageFile htmlPageFile, User currentUser) {
        if (!isOwner(htmlPageFile, currentUser)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Somente o dono pode alterar as permissoes desta pagina HTML.");
        }
    }

    private boolean canAccess(HtmlPageFile htmlPageFile, User currentUser) {
        if (isOwner(htmlPageFile, currentUser)) {
            return true;
        }

        if (htmlPageFile.isPublicFile()) {
            return true;
        }

        if (htmlPageFile.getAllowedUsers() != null
                && htmlPageFile.getAllowedUsers().stream().anyMatch(user -> user.getId().equals(currentUser.getId()))) {
            return true;
        }

        Integer currentUserDepartmentId = resolveDepartmentId(currentUser);
        Integer ownerDepartmentId = resolveDepartmentId(htmlPageFile.getUploadedBy());

        return htmlPageFile.isDepartmentAccess()
                && currentUserDepartmentId != null
                && currentUserDepartmentId.equals(ownerDepartmentId);
    }

    private boolean isOwner(HtmlPageFile htmlPageFile, User user) {
        return htmlPageFile.getUploadedBy() != null
                && htmlPageFile.getUploadedBy().getId() != null
                && htmlPageFile.getUploadedBy().getId().equals(user.getId());
    }

    private Integer resolveDepartmentId(User user) {
        if (user == null || user.getPerson() == null || user.getPerson().getDepartment() == null) {
            return null;
        }

        return user.getPerson().getDepartment().getId();
    }

    private record HtmlPageFileResponse(
            Integer id,
            String name,
            Long fileId,
            String originalFileName,
            String fileType,
            long fileSize,
            LocalDateTime createdAt,
            String uploadedBy,
            boolean publicFile,
            boolean departmentAccess,
            List<UserPermissionResponse> allowedUsers,
            boolean currentUserOwner
    ) {
        private static HtmlPageFileResponse from(HtmlPageFile htmlPageFile, boolean currentUserOwner) {
            File file = htmlPageFile.getFile();
            User user = htmlPageFile.getUploadedBy();

            return new HtmlPageFileResponse(
                    htmlPageFile.getId(),
                    htmlPageFile.getName(),
                    file != null ? file.getId() : null,
                    file != null ? file.getOriginalFileName() : null,
                    file != null ? file.getFileType() : null,
                    file != null ? file.getFileSize() : 0,
                    htmlPageFile.getCreatedAt(),
                    user != null ? user.getUsername() : null,
                    htmlPageFile.isPublicFile(),
                    htmlPageFile.isDepartmentAccess(),
                    htmlPageFile.getAllowedUsers() == null
                            ? List.of()
                            : htmlPageFile.getAllowedUsers().stream().map(UserPermissionResponse::from).toList(),
                    currentUserOwner
            );
        }
    }

    private record UserPermissionResponse(Integer id, String name) {
        private static UserPermissionResponse from(User user) {
            String name = user.getPerson() != null
                    && user.getPerson().getName() != null
                    && !user.getPerson().getName().isBlank()
                    ? user.getPerson().getName()
                    : user.getUsername();

            return new UserPermissionResponse(user.getId(), name);
        }
    }

    @Getter
    @Setter
    private static class HtmlPageFilePermissionRequest {
        private boolean publicFile;
        private boolean departmentAccess;
        private List<Integer> allowedUserIds;
    }
}
