package intranet.com.intranet.domain.enums;

import lombok.Getter;

@Getter
public enum TicketStatus {

    GLOBAL_QUEUE("Fila Global"),
    STARTED("Em andamento"),
    WAITING("Em Espera"),
    ATENDIMENTO_AGENDADO("Atendimento Agendado"),
    CLIENT("Cliente"),
    CLOSED("Concluído");

    private String description;
    TicketStatus(String description) {
        this.description = description;
    }
}
