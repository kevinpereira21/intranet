package intranet.com.intranet.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class HtmlPageFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    private User uploadedBy;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    private File file;

    private boolean publicFile = false;

    private boolean departmentAccess = false;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "html_page_file_allowed_user",
            joinColumns = @JoinColumn(
                    name = "html_page_file_id",
                    referencedColumnName = "id",
                    columnDefinition = "INT"
            ),
            inverseJoinColumns = @JoinColumn(
                    name = "user_id",
                    referencedColumnName = "id",
                    columnDefinition = "INT"
            )
    )
    private List<User> allowedUsers = new ArrayList<>();

    @Transient
    private boolean currentUserOwner;
}
