package intranet.com.intranet.infrastructure.controller.view;

import intranet.com.intranet.application.usecase.reportfolder.FindByIdReportFolder;
import intranet.com.intranet.domain.entity.ReportFolder;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Controller
@RequestMapping({"/reportfolders","relatoriopastas"})
@AllArgsConstructor
public class ReportFolderController {

    private static final String VIEW = "pages/reportfolders";

    private final FindByIdReportFolder findByIdReportFolder;

    @GetMapping("/root")
    public String root(){
        return VIEW + "/index";
    }

    @GetMapping("/{id}")
    public String reportfolder(@PathVariable Long id, Model model){
        Optional<ReportFolder> reportFolder = findByIdReportFolder.execute(id);
        model.addAttribute("reportfolderid",id);
        model.addAttribute("reportfoldername",reportFolder.get().getName());
        return VIEW + "/reportfolder";
    }
}
