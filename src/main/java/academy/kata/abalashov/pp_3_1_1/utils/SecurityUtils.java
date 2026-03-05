package academy.kata.abalashov.pp_3_1_1.utils;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.stream.Collectors;

@Component
public class SecurityUtils {
    public String joinAuthorities(Collection<? extends GrantedAuthority> authorities) {
        if (authorities == null) return "";
        return authorities.stream()
            .map(ga -> ga.getAuthority().replace("ROLE_", ""))
            .collect(Collectors.joining(" "));
    }
}
