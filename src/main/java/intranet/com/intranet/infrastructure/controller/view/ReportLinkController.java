package intranet.com.intranet.infrastructure.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping({"/reportlinks","/relatoriolinks"})
public class ReportLinkController {

    private static final String VIEW = "pages/reportlinks";

    @GetMapping
    public String index(){
        return VIEW + "/index";
    }

    @GetMapping("/view")
    public String view(){
        return VIEW + "/viewreportlinks";
    }
}
