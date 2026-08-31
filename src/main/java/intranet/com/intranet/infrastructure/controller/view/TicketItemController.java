package intranet.com.intranet.infrastructure.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping({"/ticketitems", "/chamadoitens"})
public class TicketItemController {

    private static final String VIEW = "/pages/ticketitems";

    @GetMapping
    public String index(){
        return VIEW + "/index";
    }
}
