package Stream;

import java.util.Arrays;
import java.util.List;

public class StreamBasicDemo {
    public static void main(String[] args) {
        // Data → filter → transform → collect
        List<Integer> input = Arrays.asList(1, 2, 3, 4, 5);

        List<Integer> output = input.stream() // Stream = pipeline to transform data cleanly
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .toList();

        /* count number of elem after filter */
        long count = input.stream()
                .filter(n -> n % 2 == 0)
                .count();
        System.out.println(count);

        /* sort a list using a stream */
        List<Integer> input2 = Arrays.asList(4, 2, 1, 5, 3, 6);
        output = input2.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .sorted()
                .toList();

        for (int num : output) {
            System.out.print(num + ", ");
        }
    }
}
