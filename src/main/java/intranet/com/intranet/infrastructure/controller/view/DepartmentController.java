package intranet.com.intranet.infrastructure.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping({"/departments","/departamentos"})
public class DepartmentController {

    private static final String VIEW = "pages/departments";

    @GetMapping
    public String departments(){
        return VIEW + "/index";
    }
}
