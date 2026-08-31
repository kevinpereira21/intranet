package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.HtmlPageFile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HtmlPageFileRepository extends JpaRepository<HtmlPageFile, Integer> {
}
