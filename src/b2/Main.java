package b2;

public class Main {

    public static void main(String[] args) {

        // Lambda rút gọn nhất
        PasswordValidator validator = password -> password.length() >= 8;

        String password1 = "12345678";
        String password2 = "1234";

        System.out.println("Password 1 valid: " + validator.isValid(password1));
        System.out.println("Password 2 valid: " + validator.isValid(password2));
    }
}