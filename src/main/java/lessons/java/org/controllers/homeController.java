package lessons.java.org.controllers;

import java.time.LocalTime;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/")
public class homeController {
    
    @GetMapping("/")
    public String home() {

        return "home";
    }
    
    @GetMapping("/nDue")
    public String nDue() {

        return "nDue";
    }
    
    @GetMapping("/params")
    public String params(Model model, @RequestParam(name = "name") String name) {

        model.addAttribute("name", name);
        model.addAttribute("time", LocalTime.now().getHour());

        return "params";
    }
    
    @GetMapping("/{id}")
    public String pathParams(@PathVariable("id") String bookId, Model model) {

        //model.addAttribute("bookDetail", service .getDetail(bookId));
        //model.addAttribute("bookId", bookId);
        return "detail";
    }
    
}
