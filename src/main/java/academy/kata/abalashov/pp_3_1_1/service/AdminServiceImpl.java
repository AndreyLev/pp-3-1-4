package academy.kata.abalashov.pp_3_1_1.service;

import academy.kata.abalashov.pp_3_1_1.dao.RoleDao;
import academy.kata.abalashov.pp_3_1_1.dao.UserDao;
import academy.kata.abalashov.pp_3_1_1.dto.*;
import academy.kata.abalashov.pp_3_1_1.exception.RoleNotFoundException;
import academy.kata.abalashov.pp_3_1_1.exception.UserNotFoundException;
import academy.kata.abalashov.pp_3_1_1.model.Role;
import academy.kata.abalashov.pp_3_1_1.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {
    
    private final UserDao userDao;
    private final RoleDao roleDao;
    private final PasswordEncoder passwordEncoder;
    
    public AdminServiceImpl(UserDao userDao, RoleDao roleDao, PasswordEncoder passwordEncoder) {
        this.userDao = userDao;
        this.roleDao = roleDao;
        this.passwordEncoder = passwordEncoder;
    }
    
    @Override
    public List<UserDto> getAllUsers() {
        return userDao.getAllUsers().stream()
            .map(u -> {
                return new UserDto(
                  u.getId(),
                  u.getName(),
                  u.getLastName(),
                  u.getAge(),
                  u.getEmail(),
                  u.getRoles().stream()
                              .map(r -> r.getName().replace("ROLE_", ""))
                              .toList()
                );
            }).toList();
    }
    
    @Transactional
    @Override
    public AddUserResponse addUser(AddUserRequest request) {
        User user = new User(
            request.email(), request.password(),
            request.firstName(), request.lastName(), request.age()
        );
        
        for (String role : request.roles()) {
            user.addRole(roleDao.findByName(role));
        }
        
        userDao.saveUser(user);
        return new AddUserResponse(
            user.getId(),
            user.getName(),
            user.getLastName(),
            user.getEmail(),
            user.getAge(),
            user.getRoles().stream()
                .map(r -> r.getName().replace("ROLE_", ""))
                .toList()
        );
    }
    
    @Transactional
    @Override
    public UpdateUserResponse updateUser(UpdateUserRequest request) {
        User user = userDao.findById(request.id()).orElseThrow(() -> {
           StringBuilder msg = new StringBuilder("User with id=").append(request.id()).append(" not found");
           return new UserNotFoundException(msg.toString());
        });
        user.setName(request.name());
        user.setLastName(request.lastName());
        user.setAge(request.age());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.removeAllRoles();
        request.roles().forEach(x -> {
            Role role = roleDao.findByName(x);
            if (role == null) {
                throw new RoleNotFoundException();
            }
            user.addRole(role);
        });
        
        User updatedUser = userDao.updateUser(user);
        return new UpdateUserResponse(
            updatedUser.getId(),
            updatedUser.getName(),
            updatedUser.getLastName(),
            updatedUser.getAge(),
            updatedUser.getEmail(),
            Arrays.stream(updatedUser.getRolesString().split(" ")).toList()
        );
    }
    
    @Transactional
    @Override
    public void removeUserById(Long id) {
        userDao.removeUserById(id);
    }
    
}
