package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.DigitalDocumentoHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DigitalDocumentHistoryRepository extends JpaRepository<DigitalDocumentoHistory, Integer> {
}
