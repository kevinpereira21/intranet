package intranet.com.intranet.infrastructure.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping({"/persons","/pessoas"})
public class PersonController {

    private static final String VIEW = "pages/persons";

    @GetMapping
    public String index(){
        return VIEW + "/index";
    }
}
