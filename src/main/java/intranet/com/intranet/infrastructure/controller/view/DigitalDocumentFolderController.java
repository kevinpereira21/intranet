package intranet.com.intranet.infrastructure.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;


@Controller
@RequestMapping({"/digital-document-folders","/documento-digital-pastas"})
public class DigitalDocumentFolderController {

    private static final String VIEW = "pages/digital-document-folders";

    @GetMapping
    public String index(){
        return VIEW + "/index";
    }
}
