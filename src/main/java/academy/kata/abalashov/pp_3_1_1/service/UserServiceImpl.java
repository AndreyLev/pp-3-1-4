package academy.kata.abalashov.pp_3_1_1.service;

import academy.kata.abalashov.pp_3_1_1.dao.UserDao;
import academy.kata.abalashov.pp_3_1_1.dto.UserDto;
import academy.kata.abalashov.pp_3_1_1.exception.UserNotFoundException;
import academy.kata.abalashov.pp_3_1_1.model.User;
import org.slf4j.Logger;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    
    private final Logger logger;
    private final UserDao userDao;
    
    public UserServiceImpl(UserDao userDao, Logger logger) {
        this.userDao = userDao;
        this.logger = logger;
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }
    
    @Override
    public Optional<User> getUserByEmail(String email) {
        return userDao.findByEmail(email);
    }
    
    @Override
    public UserDto getUserInfo(String email) {
        Optional<User> userOptional =  userDao.findByEmail(email);
        if (userOptional.isEmpty()) {
            return null;
        }
        User user = userOptional.get();
        return new UserDto(
            user.getId(),
            user.getName(),
            user.getLastName(),
            user.getAge(),
            user.getEmail(),
            user.getRoles().stream().map(r -> r.getName().replace("ROLE_", "")).toList()
        );
    }
}
