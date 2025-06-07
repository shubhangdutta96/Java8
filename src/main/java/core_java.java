import java.util.*;
import java.util.stream.Collectors;

public class core_java {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
        int sum = list
                .stream()
                .filter(n -> n%2==0)
                .reduce(0, Integer::sum);
        System.out.print(sum);

        int sum2 = list.stream()
                .map(i -> i*2)
                .reduce(0, Integer::sum);
        System.out.println(sum2);

        // Options is a container object which may or may not contain a non-null value.
        Optional<Integer> n = Optional.empty();
        System.out.println(n);


        /*
         * Basic problems:
         * 1. Prints the 4 longest strings from a list in decreasing order of length.

         *    This code takes a list of strings as input and processes it using Java Streams.
         *    It sorts the strings in descending order of their lengths, limits the result to the top 4 longest strings,
         *    and collects them into a new list.

         *    Example:
         *    Input: List<String> input = Arrays.asList("hello", "", "world", "java", " ", "stream", "api");
         *    Expected Output: [stream, hello, world, java]
         */

        List<String> input = Arrays.asList("hello", "", "world", "java", " ", "stream", "api");
        List<String> output = input.stream()
                                    .sorted((s1, s2) -> s2.length()-s1.length())
                                    .limit(4)
                                    .collect(Collectors.toList());

        System.out.println(output);

        Map<String, Integer> map = new HashMap<>();
        map.put("a", 10);
        map.put("b", 4);
        map.put("d", 9);
        map.put("e", 1);
        map.put("f", 0);

        /*
         * 2. Prints the keys of a map in increasing order of their values.
         *    This code takes a map as input and processes it using Java Streams.
         *    It sorts the keys of the map based on their corresponding values in increasing order,
         *    and collects the sorted keys into a new map.
         */

    }
}


// shubhang