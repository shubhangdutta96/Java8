import java.util.*;

public class core_java {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
        int sum = list
                .stream()
                .filter(n -> n%2==0)
                .reduce(0, Integer::sum);
        // System.out.print(sum);

        int sum2 = list.stream().map(i -> i*2).reduce(0, Integer::sum);
        System.out.println(sum);

        Optional<Integer> n = Optional.empty();
        System.out.println(n);
    }
}
