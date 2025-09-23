package at.ac.mdw.mydemo.web;

import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/simple")
public class SimpleFormController {

    private final static Logger logger = Logger.getLogger("at.ac.mdw.mydemo.SimpleFormController");

    @GetMapping("/form")
    public String form() {
        logger.log(Level.INFO, "calling form() method");
        String html = "<html><head>Einfaches GET Formular</head>"
            + "<body><h1>Mein Formular</h1><hr>"
            + "<form action='./save' method='GET'>"
            + "Vorname: <input type='text' name='firstname'></br>"
            + "Nachname:<input type='text' name='lastname'></br>"
            + "<input type='submit' value='senden'>"
            + "</form>"
            + "</body></html>";
        return html;
    }

    @GetMapping("/save")
    public String save(@RequestParam String firstname, @RequestParam String lastname) {
        logger.log(Level.INFO, "calling save() method");
        logger.log(Level.INFO, "firstname: " + firstname);
        logger.log(Level.INFO, "lastname: " + lastname);
        return "ok, recieved data: firstname: " + firstname + ", lastname: " + lastname;
    }

}