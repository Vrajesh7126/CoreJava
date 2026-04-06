package Stream;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class CollectorsDemo {
        public static void main(String[] args) {
                List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);

                /* collect() : converts stream → final result (List / Map / etc.) */
                list.stream().collect(Collectors.toList());

                /* USE CASE OF COLLECTORS */

                /* converted to the list */
                List<Integer> output = list.stream().collect(Collectors.toList());

                /* converted to set */
                Set<Integer> set = list.stream().collect(Collectors.toSet());

                /* Join an elements of the string */
                List<String> strInput = Arrays.asList("Vrajesh", "Vaghasiya");
                String strOutput = strInput.stream().collect(Collectors.joining("-"));
                System.out.println(strOutput);

                /* Group an elements, pass Function inside groupingBy */
                Map<String, List<Integer>> strMap = list.stream()
                                .collect(Collectors.groupingBy(n -> n % 2 == 0 ? "EVEN" : "ODD"));
                System.out.println(strMap);

                /* Partition an element, pass Partition inside partitioningBy */
                Map<Boolean, List<Integer>> boolMap = list.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));
                System.out.println(boolMap);

                /* Count of an elements of the list */
                Long count = list.stream().collect(Collectors.counting());
                System.out.println(count);

                /* Mapping (transform inside collect) */
                strMap = list.stream().collect(Collectors.groupingBy(n -> n % 2 == 0 ? "EVEN" : "ODD",
                                Collectors.mapping(n -> n * n, Collectors.toList())));
                System.out.println(strMap);

                /* reducing (for ex. sum all elements) */
                int sum = list.stream().collect(Collectors.reducing(0, (a, b) -> a + b));
                System.out.println(sum);

                sum = list.stream().reduce(0, (a, b) -> a + b);
                System.out.println(sum);

                /* Mapping using toMap */
                Map<Integer, Integer> square = list.stream().collect(Collectors.toMap(n -> n, n -> n * n));
                System.out.println(square);

                /* If toMap contains a duplicate key */
                List<Integer> duplicateList = Arrays.asList(1, 2, 3, 2);
                square = duplicateList.stream()
                                .collect(Collectors.toMap(n -> n, n -> n * n, (oldVal, newVal) -> oldVal));
                System.out.println(square);

                /* toMap needs unique key, else need merge rule */
                /*
                 * Note:
                 * Collectors = convert + group + transform stream results
                 */
        }
}
