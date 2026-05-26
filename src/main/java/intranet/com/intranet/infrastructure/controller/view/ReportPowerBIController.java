package intranet.com.intranet.infrastructure.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping({"/reportpowerbi","relatoriopowerbi"})
public class ReportPowerBIController {

    private static final String VIEW = "pages/reportpowerbi";

    @GetMapping
    public String index(){
        return VIEW + "/index";
    }
}
