import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ComparatorExample {
    public static void main(String[] args) {
        /* Custom comparator */
        /*
         * If result < 0 -> Swap
         * If result > 0 -> Ok
         * If result == 0 -> equal (no change)
         */
        Comparator<Integer> comp = (a, b) -> a - b;

        List<Integer> list = Arrays.asList(2, 5, 3, 4, 1);
        list.sort(comp);

        for (int num : list) {
            System.out.println(num);
        }
    }
}
