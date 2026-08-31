package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.Questions;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionsRepository extends JpaRepository<Questions, Integer> {
}
