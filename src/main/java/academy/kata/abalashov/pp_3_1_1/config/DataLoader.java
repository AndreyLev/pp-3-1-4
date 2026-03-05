package academy.kata.abalashov.pp_3_1_1.config;

import academy.kata.abalashov.pp_3_1_1.dao.GenerateUserDao;
import academy.kata.abalashov.pp_3_1_1.dao.RoleDao;
import academy.kata.abalashov.pp_3_1_1.dao.UserDao;
import academy.kata.abalashov.pp_3_1_1.model.Role;
import academy.kata.abalashov.pp_3_1_1.model.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataLoader implements CommandLineRunner {
    
    private final RoleDao roleDao;
    private final UserDao userDao;
    private final GenerateUserDao generateUserDao;
    private final PasswordEncoder passwordEncoder;
    private final int usersToGenerate = 10;
    
    public DataLoader(
        UserDao userDao,
        RoleDao roleDao,
        GenerateUserDao generateUserDao,
        PasswordEncoder passwordEncoder
    ) {
        this.userDao = userDao;
        this.roleDao = roleDao;
        this.generateUserDao = generateUserDao;
        this.passwordEncoder = passwordEncoder;
    }
    
    public void loadData() {
        Role adminRole = new Role("ADMIN");
        Role userRole = new Role("USER");
        
        roleDao.addRole(adminRole);
        roleDao.addRole(userRole);
        
        User abalashov = new User("balashovlab@yandex.ru", passwordEncoder.encode("admin"), "Andrei", "Balashov", (byte) 26);
        abalashov.addRole(adminRole);
        abalashov.addRole(userRole);
        userDao.saveUser(abalashov);
        
        User user = new User("user@yandex.ru", passwordEncoder.encode("user"), "Andrei", "Balashov", (byte) 26);
        user.addRole(userRole);
        userDao.saveUser(user);
        
        generateUserDao
            .generateUsers(usersToGenerate)
            .stream()
            .map(u -> {
                u.addRole(userRole);
                return u;
            })
            .forEach(u -> userDao.saveUser(u));
    }
    
    @Override
    @Transactional
    public void run(String... args) {
        loadData();
    }
}
