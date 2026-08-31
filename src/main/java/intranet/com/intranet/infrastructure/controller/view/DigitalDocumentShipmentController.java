package intranet.com.intranet.infrastructure.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping({"/digital-document-shipments", "/documentos-digitais-recebimento"})
public class DigitalDocumentShipmentController {

    private static final String VIEW = "pages/digital-document-shipments";

    @GetMapping
    public String index() {
        return VIEW + "/index";
    }
}
