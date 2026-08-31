package intranet.com.intranet.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class DigitalDocumentFolder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    private DigitalDocumentFolder parentFolder;

    @ManyToMany(fetch = FetchType.LAZY)
    private List<DigitalDocument> digitalDocuments = new ArrayList<>();

    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    private boolean publicFolder = false;

    private boolean departmentAccess = false;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "digital_document_folder_allowed_user",
            joinColumns = @JoinColumn(
                    name = "folder_id",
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

}
