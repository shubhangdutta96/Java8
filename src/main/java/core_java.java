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

        //--------------------------------------------------------
        /*
         * 2. Flattens a list of lists of strings into a single list of strings,
         *    converting each string to uppercase.
         *    This code takes a list of lists of strings as input and processes it using Java Streams.
         *    It flattens the nested lists into a single list and converts each string to uppercase.
         */

        List<List<String>> listOfLists = Arrays.asList(
            Arrays.asList("a", "b", "c"),
            Arrays.asList("d", "e"),
            Arrays.asList("f", "g", "h")
        );
        List<String> flatList = listOfLists.stream()
                .flatMap(innerList -> innerList.stream().map(String::toUpperCase))
                .collect(Collectors.toList());
        System.out.println(flatList);

        //--------------------------------------------------------
        /*
         * 2. Prints the keys of a map in increasing order of their values.
         *    This code takes a map as input and processes it using Java Streams.
         *    It sorts the keys of the map based on their corresponding values in increasing order,
         *    and collects the sorted keys into a new map.
         */
        Map<String, Integer> map = new HashMap<>();
        map.put("a", 10);
        map.put("b", 4);
        map.put("d", 9);
        map.put("e", 1);
        map.put("f", 0);

        Map<String, Integer> sortedMap = map.entrySet().stream()
                .sorted((e1, e2) -> e1.getValue() - e2.getValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, _) -> e1, // Merge function
                        LinkedHashMap::new // Use LinkedHashMap to maintain insertion order

                )
        );
        System.out.println(sortedMap);

        //------------------------------------------------------------
    }
}