package intranet.com.intranet.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

@Entity
@Getter
@Setter
public class ScheduledVisit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Timestamp date;

    private String description;

    private Timestamp conclusion;

    private Boolean cancelled = false;

    @ManyToOne(fetch = FetchType.LAZY)
    private User technical;
}
