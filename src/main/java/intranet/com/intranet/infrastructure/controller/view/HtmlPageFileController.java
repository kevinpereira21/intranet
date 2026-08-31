package intranet.com.intranet.infrastructure.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping({"/html-page-files", "/paginas-html"})
public class HtmlPageFileController {

    private static final String VIEW = "/pages/html-page-files";

    @GetMapping
    public String index() {
        return VIEW + "/index";
    }
}
