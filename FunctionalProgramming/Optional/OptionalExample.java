import java.util.Optional;

class Address {
    String city;
}

class User {
    String name;
    Address address;

    String getName() {
        return name;
    }
}

public class OptionalExample {
    public static User getUser() {
        User user = new User();
        user.name = "Vrajesh";

        user.address = new Address();
        user.address.city = "Surat";

        return user;
    }

    public static void main(String[] args) {
        User user = getUser();

        /*
         * If user or getName any one of them is null, then it will return "Guest"
         */
        String name = Optional.ofNullable(user).map(u -> u.name).orElse("Guest");
        System.out.println(name);

        /* If present */
        Optional.ofNullable(user).map(User::getName).ifPresent(System.out::println);

        /* If Present or Else */
        Optional.ofNullable(user).map(User::getName).ifPresentOrElse(System.out::println,
                () -> System.out.println("User not found"));

        /* Filter */
        Optional.ofNullable(user).filter(u -> u.getName().equals("Vrajesh"))
                .ifPresent(u -> System.out.println("User matched = " + u.getName()));

        /* If value not found, then create a default value */
        name = Optional.ofNullable(user).map(User::getName).orElseGet(() -> "Vaghasiya");
        System.out.println(name);

        /* ALL OPTIONAL METHODS WITH STRING EXAMPLE */
        System.out.println("---ALL OPTIONAL METHODS WITH STRING EXAMPLE---");

        Optional<String> present = Optional.ofNullable("Vrajesh");
        Optional<String> empty = Optional.ofNullable(null);

        /* map */
        System.out.println(present.map(String::toUpperCase).get());
        System.out.println(empty.map(String::toUpperCase).isPresent());

        /* filter */
        System.out.println(present.filter(str -> str.length() > 5).get());
        System.out.println(present.filter(str -> str.length() > 10).isPresent());
        System.out.println(empty.filter(str -> str.length() > 3).isPresent());

        /* if present : run action */
        present.ifPresent(System.out::println);
        empty.ifPresent(System.out::println);

        /* if present, or else */
        present.ifPresentOrElse(System.out::println, () -> System.out.println("Guest"));
        empty.ifPresentOrElse(System.out::println, () -> System.out.println("Guest"));

        /* or else */
        System.out.println(present.orElse("default"));
        System.out.println(empty.orElse("default"));

        /* or else get */
        present.orElseGet(() -> "default");
        empty.orElseGet(() -> "default");

        /* or else throw an exception */
        try {
            present.orElseThrow(() -> new RuntimeException());
        } catch (Exception e) {
            System.out.println("first Exception thrown...");
        }

        try {
            empty.orElseThrow(() -> new RuntimeException());
        } catch (Exception e) {
            System.out.println("second Exception thrown...");
        }

        /* check present or not */
        System.out.println(present.isPresent());
        System.out.println(empty.isPresent());

        /* check empty or not */
        System.out.println(present.isEmpty());
        System.out.println(empty.isEmpty());

        /* stream */
        present.stream().forEach(System.out::println);
        empty.stream().forEach(System.out::println);
    }
}
