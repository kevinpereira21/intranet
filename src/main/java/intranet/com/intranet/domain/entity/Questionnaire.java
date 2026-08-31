package intranet.com.intranet.domain.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.List;

@Entity
@Getter
@Setter
public class Questionnaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    private QuestionnaireModel questionnaireModel;

    private Timestamp visitDate;

    @ManyToOne(fetch = FetchType.LAZY)
    private Department department;

    @ManyToOne(fetch = FetchType.LAZY)
    private User responsible;

    @ManyToOne(fetch = FetchType.LAZY)
    private User auditor;

    private Timestamp created;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String signatureDataUrl;

    private Timestamp signedAt;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String responsibleSignatureDataUrl;

    private Timestamp responsibleSignedAt;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String auditorSignatureDataUrl;

    private Timestamp auditorSignedAt;

    @JsonManagedReference
    @OneToMany(mappedBy = "questionnaire", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuestionnaireAnswer> questionnaireAnswers;

    public void setQuestionnaireAnswers(List<QuestionnaireAnswer> questionnaireAnswers) {
        this.questionnaireAnswers = questionnaireAnswers;
        if (this.questionnaireAnswers != null) {
            this.questionnaireAnswers.forEach(answer -> answer.setQuestionnaire(this));
        }
    }

}
