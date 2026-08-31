package intranet.com.intranet.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;


@Entity
@Getter
@Setter
public class DigitalDocumentoHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Timestamp date;

    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    private DigitalDocument digitalDocument;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    private User user;
}
