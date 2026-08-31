package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.QuestionnaireAnswer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionnaireAnswerRepository extends JpaRepository<QuestionnaireAnswer, Integer> {
}
