package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.DigitalDocumentShipment;
import intranet.com.intranet.infrastructure.repository.DigitalDocumentShipmentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class DigitalDocumentShipmentGateway {

    private final DigitalDocumentShipmentRepository digitalDocumentShipmentRepository;

    public DigitalDocumentShipment save(DigitalDocumentShipment shipment) {
        return digitalDocumentShipmentRepository.save(shipment);
    }

    public Optional<DigitalDocumentShipment> findById(Integer id) {
        return digitalDocumentShipmentRepository.findById(id);
    }

    public List<DigitalDocumentShipment> findPendingForUserDepartment(Integer departmentId, Integer userId) {
        return digitalDocumentShipmentRepository.findPendingForUserDepartment(departmentId, userId);
    }
}
