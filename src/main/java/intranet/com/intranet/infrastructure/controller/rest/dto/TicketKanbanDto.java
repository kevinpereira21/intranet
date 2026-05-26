package intranet.com.intranet.infrastructure.controller.rest.dto;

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
    private String departmentName;
    private String requesterName;
    private String technicianName;
    private String openDate;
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
