package intranet.com.intranet.domain.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import intranet.com.intranet.domain.enums.TicketStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private User requester;

    @ManyToOne(fetch = FetchType.LAZY)
    private User technician;

    private TicketStatus status;

    private String description;

    @ManyToMany(fetch = FetchType.LAZY)
    private List<File> file;

    private Timestamp open;
    private Timestamp updated;
    private Timestamp closed;

    @Transient
    private String statusChangeReason;

    @ManyToMany(fetch = FetchType.LAZY)
    private List<TicketHistory> ticketHistory;

    @ManyToMany(fetch = FetchType.LAZY)
    private List<ScheduledVisit> scheduledVisit;

    @ManyToOne(fetch = FetchType.LAZY)
    private TicketCategory category;

    @JsonManagedReference
    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TicketItemQuantity> ticketItems = new ArrayList<>();

    public void setTicketItems(List<TicketItemQuantity> ticketItems) {
        this.ticketItems = ticketItems;
        if (this.ticketItems != null) {
            this.ticketItems.forEach(item -> item.setTicket(this));
        }
    }

}
