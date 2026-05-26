package intranet.com.intranet.util;

import intranet.com.intranet.domain.entity.File;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class ManagerFile {

    public File saveFile(String uploadDir, MultipartFile file, File newFile) throws IOException {

        String fileIdentification = UUID.randomUUID() + "_" + file.getOriginalFilename();
        newFile.setFileIdentification(fileIdentification);
        newFile.setFilePath(uploadDir+fileIdentification);

        Path path = Paths.get(uploadDir + fileIdentification);

        Files.createDirectories(path.getParent());

        file.transferTo(path);

        return newFile;
    }
}
