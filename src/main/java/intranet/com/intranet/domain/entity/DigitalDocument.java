package intranet.com.intranet.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import intranet.com.intranet.domain.enums.DigitalDocumentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class DigitalDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    private User openingUser;

    private Timestamp openingDate;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String contentHtml;

    @Enumerated(EnumType.STRING)
    private DigitalDocumentStatus status;

    @ManyToMany(fetch = FetchType.LAZY)
    @JsonIgnore
    private List<DigitalDocumentoHistory> history = new ArrayList<>();


    @OneToMany(mappedBy = "document", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DigitalDocumentSignature> signatures = new ArrayList<>();

}
