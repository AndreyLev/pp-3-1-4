package academy.kata.abalashov.pp_3_1_1.dto;

import academy.kata.abalashov.pp_3_1_1.model.Role;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record UpdateUserRequest(
    @NotNull Long id,
    @NotNull String name,
    @NotNull String lastName,
    @NotNull Byte age,
    @NotNull String email,
    @NotNull String password,
    @NotNull @Size(min = 1) Set<String> roles
) {
}
