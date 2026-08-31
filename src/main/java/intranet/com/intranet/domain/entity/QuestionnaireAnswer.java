package intranet.com.intranet.domain.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class QuestionnaireAnswer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    private Questionnaire questionnaire;

    @ManyToOne(fetch = FetchType.LAZY)
    private Questions questions;

    @ManyToOne(fetch = FetchType.LAZY)
    private AnswerQuestion answerQuestion;
}
