package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.application.usecase.ticket.CreateTicket;
import intranet.com.intranet.application.usecase.ticket.DeleteTicket;
import intranet.com.intranet.application.usecase.ticket.FindTicketById;
import intranet.com.intranet.application.usecase.ticket.ListAllTicket;
import intranet.com.intranet.application.usecase.ticket.UpdateTicket;
import intranet.com.intranet.application.usecase.tickethistory.CreateTicketHistory;
import intranet.com.intranet.application.gateway.ScheduledVisitGateway;
import intranet.com.intranet.application.gateway.TicketGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.ScheduledVisit;
import intranet.com.intranet.domain.entity.Ticket;
import intranet.com.intranet.domain.entity.TicketHistory;
import intranet.com.intranet.domain.entity.User;
import intranet.com.intranet.domain.enums.TicketStatus;
import intranet.com.intranet.infrastructure.dto.TicketKanbanDto;
import intranet.com.intranet.infrastructure.repository.TicketHistoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping({"/api/tickets"})
@AllArgsConstructor
public class TicketRestController {

    private final CreateTicket createTicket;
    private final DeleteTicket deleteTicket;
    private final UpdateTicket updateTicket;
    private final FindTicketById findTicketById;
    private final ListAllTicket listAllTicket;
    private final TicketGateway ticketGateway;
    private final ScheduledVisitGateway scheduledVisitGateway;
    private final UserGateway userGateway;
    private final TicketHistoryRepository ticketHistoryRepository;
    private final CreateTicketHistory createTicketHistory;

    @GetMapping
    public ResponseEntity<List<Ticket>> findAll(){
        return ResponseEntity.ok(listAllTicket.execute());
    }

    @GetMapping("/department")
    public ResponseEntity<List<TicketKanbanDto>> findByDepartment(Authentication authentication){
        List<Ticket> tickets = userGateway.findByUsername(authentication.getName())
                .map(user -> {
                    if (user.getPerson() != null && user.getPerson().getDepartment() != null) {
                        return ticketGateway.findByCategoryDepartmentId(user.getPerson().getDepartment().getId());
                    }
                    return List.<Ticket>of();
                })
                .orElse(List.of());

        String username = authentication.getName();
        return ResponseEntity.ok(tickets.stream()
                .filter(ticket -> ticket.getStatus() != TicketStatus.STARTED
                        || (ticket.getTechnician() != null && username.equals(ticket.getTechnician().getUsername())))
                .map(this::toKanbanDto)
                .collect(Collectors.toList()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ticket> findById(@PathVariable Integer id){
        Optional<Ticket> t = findTicketById.execute(id);
        return t.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/requester")
    public ResponseEntity<List<TicketKanbanDto>> findByRequester(Authentication authentication) {
        List<Ticket> tickets = userGateway.findByUsername(authentication.getName())
                .map(user -> ticketGateway.findByRequesterId(user.getId()))
                .orElse(List.of());

        return ResponseEntity.ok(tickets.stream()
                .map(this::toKanbanDto)
                .collect(Collectors.toList()));
    }

    @PostMapping
    public ResponseEntity<Ticket> create(@RequestBody Ticket ticket, Authentication authentication){
        return ResponseEntity.ok(createTicket.execute(ticket, authentication.getName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ticket> update(
            @PathVariable Integer id,
            @RequestBody Ticket ticket,
            Authentication authentication) {

        return ticketGateway.findById(id)
                .map(existing -> {
                    TicketStatus previousStatus = existing.getStatus();

                    if (ticket.getStatus() != null
                            && ticket.getStatus() != existing.getStatus()) {

                        // Valida saída do status ATENDIMENTO_AGENDADO
                        if (existing.getStatus() == TicketStatus.ATENDIMENTO_AGENDADO
                                && ticket.getStatus() != TicketStatus.ATENDIMENTO_AGENDADO
                                && existing.getScheduledVisit() != null
                                && !existing.getScheduledVisit().isEmpty()) {

                            ScheduledVisit lastVisit =
                                    existing.getScheduledVisit()
                                            .get(existing.getScheduledVisit().size() - 1);

                            boolean visitCancelled =
                                    Boolean.TRUE.equals(lastVisit.getCancelled());

                            // Não permite sair enquanto a última visita estiver pendente
                            if (lastVisit.getConclusion() == null && !visitCancelled) {
                                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                        .header(
                                                "X-Error-Message",
                                                "Não é possível mover enquanto a última visita agendada não tiver conclusão ou cancelamento."
                                        )
                                        .body((Ticket) null);
                            }
                        }

                        existing.setStatus(ticket.getStatus());

                        // Atribui automaticamente o técnico ao iniciar atendimento
                        if (ticket.getStatus() == TicketStatus.STARTED
                                && (ticket.getTechnician() == null
                                || ticket.getTechnician().getId() == null)) {

                            userGateway.findByUsername(authentication.getName())
                                    .ifPresent(existing::setTechnician);
                        }

                        // Define data de fechamento
                        if (ticket.getStatus() == TicketStatus.CLOSED
                                && existing.getClosed() == null) {

                            existing.setClosed(
                                    new Timestamp(System.currentTimeMillis()));
                        }

                        if (ticket.getStatus() != TicketStatus.CLOSED) {
                            existing.setClosed(null);
                        }

                        if (ticket.getStatus() == TicketStatus.GLOBAL_QUEUE) {
                            existing.setTechnician(null);
                        }
                    }

                    // Transferência de técnico
                    if (ticket.getTechnician() != null
                            && ticket.getTechnician().getId() != null) {

                        userGateway.findById(ticket.getTechnician().getId())
                                .ifPresent(existing::setTechnician);
                    }

                    existing.setUpdated(
                            new Timestamp(System.currentTimeMillis()));

                    Ticket updatedTicket = updateTicket.execute(existing);
                    if (ticket.getStatus() != null && ticket.getStatus() != previousStatus) {
                        createStatusHistory(updatedTicket, previousStatus, ticket.getStatus(), ticket.getStatusChangeReason(), authentication);
                    }

                    return ResponseEntity.ok(updatedTicket);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id){
        deleteTicket.execute(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/schedule")
    public ResponseEntity<ScheduledVisit> scheduleVisit(
            @PathVariable Integer id,
            @RequestBody ScheduledVisit scheduledVisit,
            Authentication authentication
    ) {
        return ticketGateway.findById(id)
                .map(ticket -> {
                    userGateway.findByUsername(authentication.getName())
                            .ifPresent(scheduledVisit::setTechnical);
                    ScheduledVisit savedVisit = scheduledVisitGateway.save(scheduledVisit);

                    if (ticket.getScheduledVisit() == null) {
                        ticket.setScheduledVisit(new ArrayList<>());
                    }
                    ticket.getScheduledVisit().add(savedVisit);
                    TicketStatus previousStatus = ticket.getStatus();
                    ticket.setStatus(TicketStatus.ATENDIMENTO_AGENDADO);
                    if (ticket.getTechnician() == null) {
                        userGateway.findByUsername(authentication.getName()).ifPresent(ticket::setTechnician);
                    }
                    ticket.setUpdated(new Timestamp(System.currentTimeMillis()));
                    updateTicket.execute(ticket);
                    createStatusHistory(ticket, previousStatus, TicketStatus.ATENDIMENTO_AGENDADO,
                            buildScheduleHistoryReason(savedVisit), authentication);
                    return ResponseEntity.ok(savedVisit);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    private void createStatusHistory(
            Ticket ticket,
            TicketStatus previousStatus,
            TicketStatus newStatus,
            String reason,
            Authentication authentication
    ) {
        TicketHistory history = new TicketHistory();
        history.setTicket(ticket);
        history.setAuthor(findAuthenticatedUser(authentication).orElse(null));
        history.setDate(new Timestamp(System.currentTimeMillis()));
        history.setDescription(buildStatusHistoryDescription(previousStatus, newStatus, reason));
        createTicketHistory.execute(history);
    }

    private String buildStatusHistoryDescription(TicketStatus previousStatus, TicketStatus newStatus, String reason) {
        String description = "STATUS ALTERADO: "
                + statusDescription(previousStatus)
                + " -> "
                + statusDescription(newStatus);

        if (reason != null && !reason.isBlank()) {
            description += ". Motivo: " + reason.trim();
        }

        return description;
    }

    private String buildScheduleHistoryReason(ScheduledVisit visit) {
        String date = visit.getDate() != null ? visit.getDate().toString() : "data não informada";
        String description = visit.getDescription() != null && !visit.getDescription().isBlank()
                ? " - " + visit.getDescription().trim()
                : "";
        return "Visita agendada para " + date + description;
    }

    private String statusDescription(TicketStatus status) {
        return status != null ? status.getDescription() : "-";
    }

    private Optional<User> findAuthenticatedUser(Authentication authentication) {
        if (authentication == null) {
            return Optional.empty();
        }
        return userGateway.findByUsername(authentication.getName());
    }

    private TicketKanbanDto toKanbanDto(Ticket ticket) {
        String categoryName = ticket.getCategory() != null ? ticket.getCategory().getName() : null;
        Integer departmentId = ticket.getCategory() != null && ticket.getCategory().getDepartment() != null
                ? ticket.getCategory().getDepartment().getId() : null;
        String departmentName = ticket.getCategory() != null && ticket.getCategory().getDepartment() != null
                ? ticket.getCategory().getDepartment().getName() : null;
        String slaName = ticket.getCategory() != null && ticket.getCategory().getTicketSLA() != null
                ? ticket.getCategory().getTicketSLA().getName() : null;
        Integer slaHours = ticket.getCategory() != null && ticket.getCategory().getTicketSLA() != null
                ? ticket.getCategory().getTicketSLA().getHours() : null;
        String requesterName = ticket.getRequester() != null ? ticket.getRequester().getUsername() : null;
        String technicianName = ticket.getTechnician() != null ? ticket.getTechnician().getUsername() : null;
        String openDate = ticket.getOpen() != null ? ticket.getOpen().toString() : null;
        String updatedDate = ticket.getUpdated() != null ? ticket.getUpdated().toString() : null;
        String lastUpdateMessage = ticketHistoryRepository.findByTicket_Id(ticket.getId()).stream()
                .max(Comparator
                        .comparing(TicketHistory::getDate, Comparator.nullsFirst(Comparator.naturalOrder()))
                        .thenComparing(TicketHistory::getId, Comparator.nullsLast(Comparator.naturalOrder())))
                .map(TicketHistory::getDescription)
                .orElse(null);

        List<TicketKanbanDto.TicketItemQuantityDto> items = List.of();
        if (ticket.getTicketItems() != null) {
            items = ticket.getTicketItems().stream()
                    .map(item -> {
                        String itemName = item.getTicketItem() != null ? item.getTicketItem().getName() : null;
                        return new TicketKanbanDto.TicketItemQuantityDto(itemName, item.getQuantity());
                    })
                    .collect(Collectors.toList());
        }

        return new TicketKanbanDto(
                ticket.getId(),
                ticket.getStatus(),
                ticket.getStatus() != null ? ticket.getStatus().getDescription() : null,
                ticket.getDescription(),
                categoryName,
                departmentId,
                departmentName,
                slaName,
                slaHours,
                requesterName,
                technicianName,
                openDate,
                updatedDate,
                lastUpdateMessage,
                items
        );
    }

}
