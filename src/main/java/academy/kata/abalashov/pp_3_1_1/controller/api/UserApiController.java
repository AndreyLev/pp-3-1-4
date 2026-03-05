package academy.kata.abalashov.pp_3_1_1.controller.api;

import academy.kata.abalashov.pp_3_1_1.dto.UserDto;
import academy.kata.abalashov.pp_3_1_1.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api/user")
public class UserApiController {
    
    private UserService userService;
    
    public UserApiController(UserService userService) {
        this.userService = userService;
    }
    
    @GetMapping
    public UserDto getInfo(Principal principal) {
        return userService.getUserInfo(principal.getName());
    }
}
