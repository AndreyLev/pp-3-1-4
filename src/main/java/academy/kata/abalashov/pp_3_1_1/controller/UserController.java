package academy.kata.abalashov.pp_3_1_1.controller;

import academy.kata.abalashov.pp_3_1_1.service.UserService;
import org.slf4j.Logger;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/user")
public class UserController {
    
    private final Logger logger;

    private final UserService userService;
    
    public UserController(UserService userService, Logger logger) {
        this.userService = userService;
        this.logger = logger;
    }
    
    @GetMapping
    public String index(Principal principal, Model model)
    {
        return "user-page";
    }
    
}