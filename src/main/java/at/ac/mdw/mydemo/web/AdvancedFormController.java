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
            + "Username: <input type='text' name='username'></br>"
            + "Password:<input type='password' name='password'></br>"
            + "<input type='submit' value='senden'>"
            + "</form>"
            + "</body></html>";
        return html;
    }

    @PostMapping("/save")
    public String save(@ModelAttribute UserData data) {
        logger.log(Level.INFO, "calling save() method");
        logger.log(Level.INFO, "username: " + data.getUsername());
        logger.log(Level.INFO, "password: " + data.getPassword());
        return "ok, recieved data: username: " + data.getUsername() + ", password: " + data.getPassword();
    }
    
}
