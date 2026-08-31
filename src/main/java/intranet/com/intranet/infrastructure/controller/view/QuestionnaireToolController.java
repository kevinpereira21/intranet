package intranet.com.intranet.infrastructure.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class QuestionnaireToolController {

    @GetMapping("/answer-questions")
    public String answerQuestions() {
        return "/pages/answerquestions/index";
    }

    @GetMapping("/questions")
    public String questions() {
        return "/pages/questions/index";
    }

    @GetMapping("/questionnaire-models")
    public String questionnaireModels() {
        return "/pages/questionnaire-models/index";
    }

    @GetMapping("/questionnaires")
    public String questionnaires() {
        return "/pages/questionnaires/index";
    }
}
