package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.File;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileRepository extends JpaRepository<File,Long> {
}
