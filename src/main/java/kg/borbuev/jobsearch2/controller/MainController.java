package kg.borbuev.jobsearch2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String showIndexPage() {
        return "redirect:/vacancies/list";
    }

}