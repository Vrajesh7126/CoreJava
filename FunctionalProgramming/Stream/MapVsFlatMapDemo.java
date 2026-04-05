package Stream;

import java.util.Arrays;
import java.util.List;

public class MapVsFlatMapDemo {
    public static void main(String[] args) {

        /* map */
        List<Integer> input1 = Arrays.asList(1, 2, 3, 4, 5);

        List<Integer> output = input1.stream()
                .map(n -> n)
                .toList();

        System.out.println(output);

        /* flatmap */
        List<List<Integer>> input2 = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6));

        output = input2.stream()
                .flatMap(l -> l.stream()) // Takes each inner stream, Flattens them into one stream
                .toList();

        System.out.println(output);
    }
}
