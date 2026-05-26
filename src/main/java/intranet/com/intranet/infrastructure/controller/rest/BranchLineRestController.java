package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.application.usecase.branchline.*;
import intranet.com.intranet.domain.entity.BranchLine;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping({"/api/branchlines","/api/ramais"})
@AllArgsConstructor
public class BranchLineRestController {

    private final CreateBranchLine createBranchLine;
    private final DeleteBranchLine deleteBranchLine;
    private final UpdateBranchLine updateBranchLine;
    private final FindBranchLineById findBranchLineById;
    private final ListAllBranchLine listAllBranchLine;

    @GetMapping
    public ResponseEntity<List<BranchLine>> findAll() {
        List<BranchLine> branchLines = listAllBranchLine.execute();
        return ResponseEntity.ok(branchLines);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BranchLine> findById(@PathVariable Integer id) {
        Optional<BranchLine> branchLine = findBranchLineById.execute(id);
        return branchLine.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<BranchLine> create(@RequestBody BranchLine branchLine) {
        BranchLine newBranchLine = createBranchLine.execute(branchLine);
        return ResponseEntity.ok(newBranchLine);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BranchLine> update(@PathVariable Integer id, @RequestBody BranchLine branchLine) {
        branchLine.setId(id);
        return ResponseEntity.ok(updateBranchLine.execute(branchLine));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        deleteBranchLine.execute(id);
        return ResponseEntity.noContent().build();
    }

}
