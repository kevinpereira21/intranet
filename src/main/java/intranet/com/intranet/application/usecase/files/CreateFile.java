package intranet.com.intranet.application.usecase.files;

import intranet.com.intranet.application.gateway.FileGateway;
import intranet.com.intranet.domain.entity.File;
import intranet.com.intranet.util.ManagerFile;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
@AllArgsConstructor
public class CreateFile {

    private final ManagerFile managerFile;
    private final FileGateway fileGateway;

    public File execute(MultipartFile file,
                        File newFile) throws IOException {

        String uploadDir = "C:/Users/lassk/Documents/intranet/";

        File savedFile = managerFile.saveFile(uploadDir, file, newFile);

        File pesistFile = fileGateway.save(savedFile);

        return pesistFile;

    }
}
