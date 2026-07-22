import java.util.ArrayList;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPI {

    public static void main(String[] args){

        List<Integer> integerList = List.of(5, 4, 8, 6,11, 3, 7, 9, 45, 86, 8);
        getEvenAndSquare(integerList);
        findFirstGreaterthanTen(integerList);
    }

    public static void getEvenAndSquare(List<Integer> integerList){

        long sum = integerList.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n).collect(Collectors.summarizingInt(n -> n)).getSum();
        System.out.println(sum);

    }

    public static void findFirstGreaterthanTen(List<Integer> integerList){
        Integer i = integerList.stream().filter(n -> n > 10).findFirst().get();
        System.out.println("Frist number >10 is " +i);

        long count = integerList.stream().filter(n -> n > 5).count();
        System.out.println("Count of numbers >5 is " +count);

        Integer reduced = integerList.stream().reduce(0, (a, b) -> a + b);
        System.out.println("Sum of number using reduce is " +reduced);

        IntSummaryStatistics intSummaryStatistics = integerList.stream().collect(Collectors.summarizingInt(n -> n));
        System.out.println("Sum of number using SummaryStatistics  is " +intSummaryStatistics.getSum());

        integerList.stream().sorted(Comparator.reverseOrder()).toList().forEach(System.out::println);
    }


}
