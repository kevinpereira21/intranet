package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.application.usecase.reportlink.*;
import intranet.com.intranet.domain.entity.ReportLink;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping({"/api/reportlinks", "/api/links-relatorio"})
@AllArgsConstructor
public class ReportLinkRestController {

    private final CreateReportLink createReportLink;
    private final DeleteReportLink deleteReportLink;
    private final UpdateReportLink updateReportLink;
    private final FindReportLinkById findReportLinkById;
    private final ListAllReportLink listAllReportLink;

    @GetMapping
    public ResponseEntity<List<ReportLink>> findAll() {
        List<ReportLink> reportLinks = listAllReportLink.execute();
        return ResponseEntity.ok(reportLinks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReportLink> findById(@PathVariable Integer id) {
        Optional<ReportLink> reportLink = findReportLinkById.execute(id);

        return reportLink
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ReportLink> create(@RequestBody ReportLink reportLink) {
        ReportLink newReportLink = createReportLink.execute(reportLink);
        return ResponseEntity.ok(newReportLink);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReportLink> update(@PathVariable Integer id,
                                             @RequestBody ReportLink reportLink) {
        reportLink.setId(id);
        return ResponseEntity.ok(updateReportLink.execute(reportLink));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        deleteReportLink.execute(id);
        return ResponseEntity.noContent().build();
    }

}
