package academy.kata.abalashov.pp_3_1_1.dao;

import academy.kata.abalashov.pp_3_1_1.model.Role;

import java.util.List;

public interface RoleDao {
    List<Role> getAll();
    void addRole(Role role);
    Role findByName(String name);
}
