package intranet.com.intranet.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@ToString
public class ReportFolder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    private ReportFolder parentFolder;

    @ManyToMany(fetch = FetchType.LAZY)
    private List<File> files = new ArrayList<>();

    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    private boolean publicFolder = false;

    private boolean departmentAccess = false;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "report_folder_allowed_user",
            joinColumns = @JoinColumn(
                    name = "folder_id",
                    referencedColumnName = "id",
                    columnDefinition = "BIGINT"
            ),
            inverseJoinColumns = @JoinColumn(
                    name = "user_id",
                    referencedColumnName = "id",
                    columnDefinition = "INT"
            )
    )
    private List<User> allowedUsers = new ArrayList<>();

}
