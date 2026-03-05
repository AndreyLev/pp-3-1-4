package academy.kata.abalashov.pp_3_1_1.service;

import academy.kata.abalashov.pp_3_1_1.dto.*;

import java.util.List;

public interface AdminService {
    
    List<UserDto> getAllUsers();
    AddUserResponse addUser(AddUserRequest request);
    UpdateUserResponse updateUser(UpdateUserRequest request);
    void removeUserById(Long id);
    
}
