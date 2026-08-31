package intranet.com.intranet.infrastructure.controller.view;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping({"/tickets","/chamados"})
@AllArgsConstructor
public class TicketController {

    private static final String VIEW = "pages/tickets";

    @GetMapping
    public String index() {
        return VIEW + "/kanban";
    }

    @GetMapping({"/new","/novo"})
    public String create(){
        return VIEW + "/create";
    }

    @GetMapping({"/client","/cliente"})
    public String clientView(){
        return VIEW + "/client";
    }

}
