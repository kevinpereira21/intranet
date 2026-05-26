package intranet.com.intranet.domain.enums;

import lombok.Getter;

@Getter
public enum TicketStatus {

    GLOBAL_QUEUE("Fila Global"),
    STARTED("Iniciado"),
    WAITING("Em Espera"),
    ATENDIMENTO_AGENDADO("Atendimento Agendado"),
    CLOSED("Concluído");

    private String description;
    TicketStatus(String description) {
        this.description = description;
    }
}
