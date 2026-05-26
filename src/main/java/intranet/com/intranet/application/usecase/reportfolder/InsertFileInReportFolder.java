package intranet.com.intranet.application.usecase.reportfolder;

import intranet.com.intranet.application.usecase.files.CreateFile;
import intranet.com.intranet.domain.entity.File;
import intranet.com.intranet.domain.entity.ReportFolder;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class InsertFileInReportFolder {

    private final CreateFile createFile;
    private final UpdateReportFolder updateReportFolder;

    public void execute(Optional<ReportFolder> reportFolder, File newFile, MultipartFile file) throws IOException {

        File persistFile = createFile.execute(file, newFile);

        if (reportFolder.isPresent()) {
            ReportFolder folder = reportFolder.get();
            folder.getFiles().add(persistFile);
            updateReportFolder.execute(folder);
        }

    }
}
