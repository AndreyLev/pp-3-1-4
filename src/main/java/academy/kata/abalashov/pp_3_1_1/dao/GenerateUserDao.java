package academy.kata.abalashov.pp_3_1_1.dao;

import academy.kata.abalashov.pp_3_1_1.model.User;

import java.util.List;

public interface GenerateUserDao {
    List<User> generateUsers(int count);
}
