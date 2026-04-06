import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class MethodReference {
    public static void main(String[] args) {
        /* Static Method reference */
        Function<Integer, Integer> absFunc = Math::abs;
        System.out.println(absFunc.apply(-10));

        /* Instance method (object) */
        Consumer<String> consumer = System.out::println;
        consumer.accept("Vrajesh Vaghasiya");

        /* Instance method (class) */
        Function<String, String> upperCaseFunc = String::toUpperCase;
        List<String> list = Arrays.asList("a", "b", "c");
        List<String> upperCaseList = list.stream().map(upperCaseFunc).toList();

        System.out.println(upperCaseList);

        /* Constructor reference */
        Supplier<List<Integer>> supplierOfArray = ArrayList::new;
        List<Integer> intList = supplierOfArray.get();
    }
}
