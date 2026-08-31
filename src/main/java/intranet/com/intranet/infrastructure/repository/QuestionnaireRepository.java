package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.Questionnaire;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionnaireRepository extends JpaRepository<Questionnaire, Integer> {
}
