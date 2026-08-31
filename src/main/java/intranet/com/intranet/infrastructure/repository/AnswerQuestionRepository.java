package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.AnswerQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerQuestionRepository extends JpaRepository<AnswerQuestion, Integer> {
}
