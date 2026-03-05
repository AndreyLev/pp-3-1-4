package academy.kata.abalashov.pp_3_1_1.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record AddUserRequest(
    @NotNull String firstName,
    @NotNull String lastName,
    @NotNull Byte age,
    @NotNull String email,
    @NotNull String password,
    @NotNull @Size(min = 1) List<String> roles
) {
}
