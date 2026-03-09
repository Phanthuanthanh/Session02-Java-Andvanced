package b6;

public class Main {

    public static void main(String[] args) {

        UserProcessor processor = UserUtils::convertToUpperCase;

        User user = new User("john");

        String result = processor.process(user);

        System.out.println(result);
    }
}
