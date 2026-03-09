package b4;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {

        List<User> users = new ArrayList<>();
        users.add(new User("admin"));
        users.add(new User("john"));
        users.add(new User("anna"));

        Function<User, String> getUsername = User::getUsername;

        for (User user : users) {
            System.out.println(getUsername.apply(user));
        }
        Consumer<String> print = System.out::println;

        print.accept("Hello Java 8");

        Supplier<User> createUser = User::new;

        User newUser = createUser.get();

        System.out.println(newUser);
    }
}
