package at.ac.mdw.mydemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/")
    public String home() {
        return "Hallo! Willkommen zu meiner Spring Boot Demo App 🌟";
    }

    @GetMapping("/demo")
    public String demo() {
        return "Dies ist eine Demo-Seite unter /demo";
    }
}