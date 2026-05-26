package intranet.com.intranet.application.usecase.files;

import intranet.com.intranet.application.gateway.FileGateway;
import intranet.com.intranet.domain.entity.File;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class FindFileById {

    private final FileGateway fileGateway;

    public Optional<File> execute(Long id){
        return fileGateway.findById(id);
    }
}
