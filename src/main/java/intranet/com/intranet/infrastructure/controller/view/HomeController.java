package intranet.com.intranet.infrastructure.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping({"/","/home"})
public class HomeController {

    private static final String VIEW = "pages/home";

    @GetMapping
    public String index() {
        return VIEW + "/index";
    }
}
