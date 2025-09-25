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
            + "Username: <input type='text' name='username'></br>"
            + "Passwort:<input type='password' name='password'></br>"
            + "<input type='submit' value='senden'>"
            + "</form>"
            + "</body></html>";
        return html;
    }

    @GetMapping("/save")
    public String save(@RequestParam String username, @RequestParam String password) {
        logger.log(Level.INFO, "calling save() method");
        logger.log(Level.INFO, "username: " + username);
        logger.log(Level.INFO, "password: " + password);
        return "ok, recieved data: username: " + username + ", password: " + password;
    }

}