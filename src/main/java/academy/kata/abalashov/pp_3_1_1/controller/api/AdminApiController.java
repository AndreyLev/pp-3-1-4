package academy.kata.abalashov.pp_3_1_1.controller.api;

import academy.kata.abalashov.pp_3_1_1.dto.*;
import academy.kata.abalashov.pp_3_1_1.service.AdminService;
import academy.kata.abalashov.pp_3_1_1.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminApiController {
    
    private final AdminService adminService;
    private final UserService userService;
    private final Logger logger;
    
    public AdminApiController(AdminService adminService, UserService userService, Logger logger) {
        this.adminService = adminService;
        this.userService = userService;
        this.logger = logger;
    }
    
    @GetMapping("/users")
    public List<UserDto> getAllUsers() {
        return adminService.getAllUsers();
    }
    
    @PostMapping("/user")
    public AddUserResponse createUser(@Valid @RequestBody AddUserRequest request, Model model) {
        logger.info("request={}", request);
        return adminService.addUser(request);
    }
    
    @DeleteMapping("/user")
    public ResponseEntity removeUser(@RequestParam @NonNull Long id)
    {
        logger.info("Запрос на удаление пользователя с id={}", id);
        adminService.removeUserById(id);
        return ResponseEntity.ok().build();
    }
    
    @PutMapping("/user")
    public UpdateUserResponse updateUser(@Valid @RequestBody UpdateUserRequest request)
    {
        return adminService.updateUser(request);
    }
    
}
