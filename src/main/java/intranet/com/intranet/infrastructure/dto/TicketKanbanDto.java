package intranet.com.intranet.infrastructure.dto;

import intranet.com.intranet.domain.enums.TicketStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TicketKanbanDto {

    private Long id;
    private TicketStatus status;
    private String statusDescription;
    private String description;
    private String categoryName;
    private Integer departmentId;
    private String departmentName;
    private String slaName;
    private Integer slaHours;
    private String requesterName;
    private String technicianName;
    private String openDate;
    private String updatedDate;
    private String lastUpdateMessage;
    private List<TicketItemQuantityDto> ticketItems;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TicketItemQuantityDto {
        private String itemName;
        private Integer quantity;
    }
}
