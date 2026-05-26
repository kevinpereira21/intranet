package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.File;
import intranet.com.intranet.infrastructure.repository.FileRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class FileGateway {

    private final FileRepository fileRepository;

    public List<File> listAll(String id){
        return fileRepository.findAll();
    }

    public Optional<File> findById(Long id){
        return fileRepository.findById(id);
    }

    public File save(File file){
        return fileRepository.save(file);
    }

    public void deleteById(Long id){
        fileRepository.deleteById(id);
    }
}
