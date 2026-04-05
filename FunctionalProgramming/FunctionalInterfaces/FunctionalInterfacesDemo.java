import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfacesDemo {
    public static void main(String[] args) {
        /* Function */
        /* Function<Input, Output> */
        Function<Integer, Integer> square = x -> x * x;
        int ans = square.apply(5);
        System.out.println(ans);

        /* Predicate */
        /*
         * Predicate<Input>
         * Output = boolean
         */
        Predicate<Integer> isEven = x -> x % 2 == 0;
        System.out.println(isEven.test(4));
        System.out.println(isEven.test(3));

        /* Consumer */
        /*
         * Consumer<Integer>
         * Output = nothing(Just consume it)
         */
        Consumer<Integer> print = x -> System.out.println(x);
        print.accept(4);

        /* Supplier */
        /*
         * Supplier<Output>
         * Input = nothing(Just supply a value)
         */
        Supplier<String> value = () -> "Vrajesh Vaghasiya";
        System.out.println(value.get());

        /* Use Function, Predictae, Consumer */
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        list.stream()
                .filter(isEven) // Predicate
                .map(square) // Function
                .forEach(print); // Consumer
    }
}
