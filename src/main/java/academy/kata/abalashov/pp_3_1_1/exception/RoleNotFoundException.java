package academy.kata.abalashov.pp_3_1_1.exception;

public class RoleNotFoundException extends RuntimeException {
    
    public RoleNotFoundException() {
    }
    
    public RoleNotFoundException(String message) {
        super(message);
    }
}
