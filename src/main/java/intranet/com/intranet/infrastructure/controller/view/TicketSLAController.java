package intranet.com.intranet.infrastructure.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping({"/ticketslas", "/chamadoslas"})
public class TicketSLAController {

    private static final String VIEW = "/pages/ticketslas";

    @GetMapping
    public String index() {
        return VIEW + "/index";
    }
}
