package at.ac.mdw.mydemo.web;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.web.bind.annotation.RequestMapping;
import at.ac.mdw.mydemo.model.UserData;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import at.ac.mdw.mydemo.service.UserService;
import java.util.ArrayList;

@Controller
@RequestMapping("/list")
public class ListController {

    public final static Logger logger = Logger.getLogger("at.ac.mdw.mydemo.ListController");

    @Autowired
    private UserService service;

    @GetMapping("/users")
    public String users(Model model) {
        List<UserData> users = new ArrayList<>();
        users.add(new UserData(Long.valueOf(3), "max", "Test123!"));
        users.add(new UserData(Long.valueOf(4), "joe", "123Test!"));
        model.addAttribute("users", users);
        model.addAttribute("message", "User List with test data");
        return "list/users";
    }

    @GetMapping("/allusers")
    public String allusers(Model model) {
        List<UserData> users = new ArrayList<>();
        try {
            users = service.getAllUsers();
        } catch (Exception ex) {
            logger.log(Level.SEVERE, "Fehler beim Laden der Userliste", ex);
            model.addAttribute("errorMessage", "Fehler beim Laden der Userliste: " + ex.getMessage());
        }
        model.addAttribute("users", users);
        model.addAttribute("message", "User List from database");
        return "list/users";
    }

}