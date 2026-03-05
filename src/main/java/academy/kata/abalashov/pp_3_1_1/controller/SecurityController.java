package academy.kata.abalashov.pp_3_1_1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class SecurityController {
    @RequestMapping("/login")
    public String index() {
        return "login";
    }
}
