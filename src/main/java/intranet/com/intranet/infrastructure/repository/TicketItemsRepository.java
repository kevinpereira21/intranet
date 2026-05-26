package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.TicketItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketItemsRepository extends JpaRepository<TicketItem, Integer> {

    List<TicketItem> findByCategory_Id(Integer categoryId);

}
