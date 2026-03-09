package b2;

@FunctionalInterface
public interface PasswordValidator {
    boolean isValid(String password);
}
