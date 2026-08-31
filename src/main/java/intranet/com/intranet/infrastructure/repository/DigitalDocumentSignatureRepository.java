package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.DigitalDocumentSignature;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DigitalDocumentSignatureRepository extends JpaRepository<DigitalDocumentSignature, Integer> {

    boolean existsByDocumentIdAndUserId(Integer documentId, Integer userId);
}
