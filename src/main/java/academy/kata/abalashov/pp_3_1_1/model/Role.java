package academy.kata.abalashov.pp_3_1_1.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.GenerationType;
import jakarta.persistence.FetchType;
import org.springframework.security.core.GrantedAuthority;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "roles")
public class Role implements GrantedAuthority {
    
    private static final String ROLE_PREFIX = "ROLE_";
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "role_name", nullable = false, updatable = false, unique = true)
    private String name;
    
    @ManyToMany(
        mappedBy = "roles",
        fetch = FetchType.LAZY
    )
    private Set<User> users = new HashSet<>();
    
    public Role(String name) {
        this.name = name;
    }
    
    public Role() {
    
    }
    
    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Role)) {
            return false;
        }
        Role otherRole = (Role) obj;
        return name.equals(otherRole.name);
    }
    
    @Override
    public int hashCode() {
        return name.hashCode();
    }
    
    public Set<User> getUsers() {
        return users;
    }
    
    public String getName() {
        return name;
    }
    
    @Override
    public String getAuthority() {
        return ROLE_PREFIX + name;
    }
    
}
