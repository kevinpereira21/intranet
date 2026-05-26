package intranet.com.intranet.infrastructure.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping({"/branchlines","/ramais"})
public class BranchLineController {

     private static final String VIEW = "pages/branchlines";

     @GetMapping
     public String index(){
         return VIEW + "/index";
     }
}
