package at.ac.mdw.mydemo.web;

import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.web.bind.annotation.RequestMapping;

import at.ac.mdw.mydemo.model.UserData;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequestMapping("/responsive")
public class ResponsiveFormController {

    private final static Logger logger = Logger.getLogger("at.ac.mdw.mydemo.ResponsiveFormController");

    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("message", "Bootstrap Template Form");
        return "responsive/form"; 
    }

    @PostMapping("/save")
    public String save(@ModelAttribute UserData data, Model model) {
        logger.log(Level.INFO, "calling save() method");
        logger.log(Level.INFO, "firstname: " + data.getFirstname());
        logger.log(Level.INFO, "lastname: " + data.getLastname());
        model.addAttribute("message", "Data from Template Form");
        model.addAttribute("firstname", data.getFirstname());
        model.addAttribute("lastname", data.getLastname());
        return "responsive/save";
    }

}