package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.application.usecase.files.FindFileById;
import intranet.com.intranet.application.usecase.reportfolder.*;
import intranet.com.intranet.domain.entity.File;
import intranet.com.intranet.domain.entity.ReportFolder;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.nio.file.Path;
import java.nio.file.Paths;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping({"/api/reportfolders","/api/relatoriopastas"})
@AllArgsConstructor
public class ReportFolderRestController {

    private final FindByParentFolderIsNull findByParentFolderIsNull;
    private final ListAllReportFolder listAllReportFolder;
    private final CreateReportFolder createReportFolder;
    private final DeleteReportFolder deleteReportFolder;
    private final FindByParentFolder findByParentFolder;
    private final FindByIdReportFolder findByIdReportFolder;
    private final InsertFileInReportFolder insertFileInReportFolder;
    private final FindFileById findFileById;
    private final RemoveFileInReportFolder removeFileInReportFolder;

    @GetMapping({"/root","/raiz"})
    public ResponseEntity<List<ReportFolder>> root(){
        return ResponseEntity.ok(findByParentFolderIsNull.execute());
    }

    @GetMapping
    public ResponseEntity<List<ReportFolder>> findAll(){
        return ResponseEntity.ok(listAllReportFolder.execute());
    }

    @GetMapping("/byparentfolder/{id}")
    public ResponseEntity<List<ReportFolder>> findByParentFolderId(@PathVariable Long id){
        return ResponseEntity.ok(findByParentFolder.execute(id));
    }

    @GetMapping("/files/{id}")
    public ResponseEntity<List<File>> findFilesByReportFolder(@PathVariable Long id){
        Optional<ReportFolder> reportFolder = findByIdReportFolder.execute(id);
        Optional<List<File>> files = Optional.ofNullable(reportFolder.get().getFiles());
        return files.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ReportFolder> save(@RequestBody ReportFolder reportFolder){
        return ResponseEntity.ok(createReportFolder.execute(reportFolder));
    }

    @PostMapping("/upload")
    public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file,
                                    @RequestParam("fileName") String fileName,
                                    @RequestParam("reportFolderId")Long id) throws IOException {
        Optional<ReportFolder> reportFolder = findByIdReportFolder.execute(id);
        File newFile = new File(fileName,file.getOriginalFilename(),file.getContentType(),file.getSize());

        insertFileInReportFolder.execute(reportFolder,newFile, file);

        return ResponseEntity.ok().build();
    }

    @GetMapping("/files/view/{id}")
    public ResponseEntity<Resource> viewFile(@PathVariable Long id) throws Exception {

        Optional<File> file = findFileById.execute(id);

        Path path = Paths.get(file.get().getFilePath());

        Resource resource = new UrlResource(path.toUri());

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(file.get().getFileType()))
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\"" + file.get().getOriginalFileName() + "\""
                )
                .body(resource);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReportFolder> update(@PathVariable Long id, @RequestBody ReportFolder reportFolder){
        reportFolder.setId(id);
        return ResponseEntity.ok(createReportFolder.execute(reportFolder));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        deleteReportFolder.execute(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/removefile/{fileid}")
    public ResponseEntity<Void> delete(@PathVariable Long fileid,
                                       @RequestParam("reportFolderId") Long reportFolderId){

        Optional<ReportFolder> reportFolder = findByIdReportFolder.execute(reportFolderId);

        Optional<File> file = findFileById.execute(fileid);

        if(reportFolder.isEmpty() || file.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        removeFileInReportFolder.execute(reportFolder.get(), file.get());

        return ResponseEntity.noContent().build();
    }
}
