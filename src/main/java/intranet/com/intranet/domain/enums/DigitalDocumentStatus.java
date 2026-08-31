package intranet.com.intranet.domain.enums;

import lombok.Getter;

@Getter
public enum DigitalDocumentStatus {

    STARTED("Criado"),
    RECEIPT("Aguardando Recebimento"),
    RECEIVED("Recebido"),
    REJECTED("Rejeitado"),
    COMPLETED("Concluído");

    private String description;
    DigitalDocumentStatus(String description) {
        this.description = description;
    }
}
