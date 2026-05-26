package intranet.com.intranet.infrastructure.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping({"/ticketcategories","chamadocategorias"})
public class TicketCategoryController {

    private final static String VIEW = "/pages/ticketcategories";

    @GetMapping
    public String showTicketCategory(){
        return VIEW+"/index";
    }
}
