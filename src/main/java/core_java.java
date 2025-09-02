import java.sql.SQLOutput;
import java.util.*;
import java.util.stream.Collectors;
import java.util.concurrent.CopyOnWriteArrayList;

public class core_java {
    public static void main(String[] args) {
        System.out.println("Shubhang Dutta");
        CopyOnWriteArrayList<Integer> list4 = new CopyOnWriteArrayList<>();
        list4.add(1);
        list4.add(2);
        for (int num : list4) {
            list4.add(num+1); // No ConcurrentModificationException
        }
        System.out.println(list4);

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

        List<String> input = List.of("hello", "", "world", "java", " ", "stream", "api");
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
                        Map.Entry::getKey,  // this is the key of new Map
                        Map.Entry::getValue, // this is the value of new Map
                        (e1, _) -> e1, // Merge function (the value associated with keys are duplicate it keeps the first one).
                        LinkedHashMap::new // Use LinkedHashMap to maintain insertion order

                )
        );
        System.out.println(sortedMap);

        //------------------------------------------------------------

        List<List<Integer>> list2 = List.of(List.of(1, 2, 3), List.of(4, 5, 6), List.of(7, 8, 9));
        List<Integer> flattenList = list2.stream()
                .flatMap(x ->
                        x.stream()
                        .map(y -> y+2)
                )
                .toList();

        System.out.println(flattenList);

        String s1 = new String("Ram"); // objects are created in heap memory and string literal: "Ram" is created in string pool
        String s3 = s1.intern();
        String s2 = "Ram"; // now that "Ram" is already in string pool, it will not create a new object in string pool, it will point to the same object in string pool.
        System.out.println("String Comparison: " + (s3 == s2)); // false, because s1 is a new object in heap memory and s2 is a reference to the object in string pool.


//        custom.main(new String[]{});
    }
}

class custom {
    public static void main(String[] args) {
        try {
            method1("dummy");
        } catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        } /* catch (FileNotFoundException e) {   This will not be caught because method1 does not throw FileNotFoundException
            System.out.println(e.getMessage());
        } */
    }

    public static void method1(String name) throws ClassNotFoundException,  InterruptedException{
        if (name.equals("dummy")) throw new ClassNotFoundException("Class Not Found Exception");
        else if (name.equals("Interrupted")) throw new InterruptedException("Interrupted Exception");

    }
}