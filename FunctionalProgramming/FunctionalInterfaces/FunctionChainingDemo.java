import java.util.function.Function;

public class FunctionChainingDemo {
    public static void main(String[] args) {
        Function<Integer, Integer> multiplyByTwo = x -> x * 2;
        Function<Integer, Integer> addThree = x -> x + 3;

        /* First execute multiple by two then execute add three */
        Function<Integer, Integer> result = multiplyByTwo.andThen(addThree);
        System.out.println(result.apply(10));

        /* First execute add three and then execute multiply by two */
        result = multiplyByTwo.compose(addThree);
        System.out.println(result.apply(10));

        /* Read use case with a String operations */
        Function<String, String> trim = str -> str.trim();
        Function<String, String> upperCase = str -> str.toUpperCase();
        Function<String, Integer> length = str -> str.length();

        Function<String, Integer> strResult = trim.andThen(upperCase).andThen(length);
        System.out.println(strResult.apply("  vrajesh vaghasiya   "));
    }
}
