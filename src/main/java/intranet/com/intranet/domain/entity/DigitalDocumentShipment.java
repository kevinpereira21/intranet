package intranet.com.intranet.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

@Entity
@Getter
@Setter
public class DigitalDocumentShipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String message;

    @ManyToOne(fetch = FetchType.LAZY)
    private Department destinationDepartment;

    @ManyToOne(fetch = FetchType.LAZY)
    private User destinationUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    private User sender;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    private User receiver;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    private DigitalDocument document;

    private Timestamp sendDate;

    private Timestamp receiveDate;

}
