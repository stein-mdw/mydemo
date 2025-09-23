package at.ac.mdw.mydemo.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import at.ac.mdw.mydemo.model.UserData;

import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/advanced")
public class AdvancedFormController {

    private final static Logger logger = Logger.getLogger("at.ac.mdw.mydemo.AdvancedFormController");

    @GetMapping("/form")
    public String form() {
        logger.log(Level.INFO, "calling form() method");
        String html = "<html><head>Einfaches POST Formular</head>"
            + "<body><h1>Mein Formular</h1><hr>"
            + "<form action='./save' method='POST'>"
            + "Vorname: <input type='text' name='firstname'></br>"
            + "Nachname:<input type='text' name='lastname'></br>"
            + "<input type='submit' value='senden'>"
            + "</form>"
            + "</body></html>";
        return html;
    }

    @PostMapping("/save")
    public String save(@ModelAttribute UserData data) {
        logger.log(Level.INFO, "calling save() method");
        logger.log(Level.INFO, "firstname: " + data.getFirstname());
        logger.log(Level.INFO, "lastname: " + data.getLastname());
        return "ok, recieved data: firstname: " + data.getFirstname() + ", lastname: " + data.getLastname();
    }
    
}
