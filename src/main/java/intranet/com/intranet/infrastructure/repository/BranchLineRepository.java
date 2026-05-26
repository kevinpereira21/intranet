package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.BranchLine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BranchLineRepository extends JpaRepository<BranchLine, Integer> {
}
