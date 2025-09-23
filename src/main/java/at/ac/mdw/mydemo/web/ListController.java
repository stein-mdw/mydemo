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
import at.ac.mdw.mydemo.service.ListService;
import java.util.ArrayList;

@Controller
@RequestMapping("/list")
public class ListController {

    public final static Logger logger = Logger.getLogger("at.ac.mdw.mydemo.ListController");

    @Autowired
    private ListService service;

    @GetMapping("/users")
    public String list(Model model) {
        List<UserData> users = new ArrayList<>();
        users.add(new UserData(Long.valueOf(1), "Max", "Mustermann"));
        users.add(new UserData(Long.valueOf(2), "Erika", "Musterfrau"));
        users.add(new UserData(Long.valueOf(3), "John", "Doe"));
        users.add(new UserData(Long.valueOf(4), "Jane", "Doe"));
        model.addAttribute("users", users);
        return "list/users";
    }

}