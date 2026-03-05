package academy.kata.abalashov.pp_3_1_1.dto;

import java.util.List;

public record UpdateUserResponse(
    Long id,
    String name,
    String lastName,
    Byte age,
    String email,
    List<String> roles
) {
}
