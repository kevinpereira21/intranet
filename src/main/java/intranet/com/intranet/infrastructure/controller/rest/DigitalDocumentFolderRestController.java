package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.application.usecase.digitaldocumentfolder.*;
import intranet.com.intranet.domain.entity.DigitalDocumentFolder;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping({"/api/digital-document-folders","/api/documento-digital-pastas"})
@AllArgsConstructor
public class DigitalDocumentFolderRestController {

    private final FindAllDocumentFolderByUserId findAllDocumentFolderByUserId;
    private final FindAllDocumentFolderByParentId findAllDocumentFolderByParentId;
    private final FindDocumentFolderById findDocumentFolderById;
    private final CreateDocumentFolder createDocumentFolder;
    private final UpdateDocumentFolder updateDocumentFolder;
    private final DeleteDocumentFolder deleteDocumentFolder;

    @GetMapping
    public ResponseEntity<List<DigitalDocumentFolder>> getDigitalDocumentFolders(Authentication authentication) {
        return ResponseEntity.ok().body(findAllDocumentFolderByUserId.execute(authentication.getName()));
    }

    @GetMapping("/all")
    public ResponseEntity<List<DigitalDocumentFolder>> getAllDigitalDocumentFolders(Authentication authentication) {
        return ResponseEntity.ok().body(findAllDocumentFolderByUserId.executeAll(authentication.getName()));
    }

    @GetMapping("/parent/{id}")
    public ResponseEntity<List<DigitalDocumentFolder>> getDigitalDocumentFolderById(@PathVariable Integer id,
                                                                                   Authentication authentication) {
        return ResponseEntity.ok().body(findAllDocumentFolderByParentId.execute(id, authentication.getName()));
    }

    @GetMapping("{id}")
    public ResponseEntity<Optional<DigitalDocumentFolder>> getDocumentFolderById(@PathVariable Integer id) {
        return ResponseEntity.ok().body(findDocumentFolderById.execute(id));
    }

    @PostMapping
    public ResponseEntity<DigitalDocumentFolder> createDocumentFolder(@RequestBody DigitalDocumentFolder digitalDocumentFolder,
                                                                      Authentication authentication) {
        return ResponseEntity.ok().body(createDocumentFolder.execute(digitalDocumentFolder,authentication.getName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DigitalDocumentFolder> updateDocumentFolder(@PathVariable Integer id,
                                                                      @RequestBody DigitalDocumentFolder digitalDocumentFolder,
                                                                      Authentication authentication) {
        digitalDocumentFolder.setId(id);
        return ResponseEntity.ok().body(updateDocumentFolder.execute(digitalDocumentFolder,authentication.getName()));
    }

    @DeleteMapping("{id}")
    public void deleteDocumentFolder(@PathVariable Integer id) {
        deleteDocumentFolder.execute(id);
    }
}
