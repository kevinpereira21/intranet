package intranet.com.intranet.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class File {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private String fileType;

    private long fileSize;

    private String filePath;

    private String originalFileName;

    private String fileIdentification;

    @ManyToOne(fetch = FetchType.LAZY)
    private User uploadedUser;

    private LocalDateTime uploadedAt;

    public File(){

    }

    public File(String fileName, String originalFileName, String fileType, long fileSize) {
        this.fileName = fileName;
        this.fileType = fileType;
        this.fileSize = fileSize;
        this.originalFileName = originalFileName;
    }
}
