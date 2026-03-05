package academy.kata.abalashov.pp_3_1_1.dto;

import java.util.List;

public record AddUserResponse(
    Long id,
    String name,
    String lastName,
    String email,
    Byte age,
    List<String> roles
) {
}
