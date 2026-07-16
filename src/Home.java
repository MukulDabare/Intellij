import java.lang.reflect.Array;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Home {
    public static void main(String[] args) {
        // BiFunction<Integer,Integer, Integer> f1= (i, j)->i*4+j*10;
        // System.out.println("Answer is "+f1.apply(5,5));
        //getCount("slaadjvnkwvbdsvnckjdhvoeenou").forEach((k)->System.out.println("Key "+k));
        //getEvenNumber(List.of(12,15,14,8,16)).forEach(s->System.out.print(s+", "));
        List<Integer> integerList = List.of(12, 15, 14, 8, 16);
        List<String> stringList = List.of("Rahul", "Manik", "Parth");
        Optional<Integer> max = integerList.stream().max(Integer::compare);
        System.out.println(max.get());
        System.out.println(integerList.stream().mapToInt(i -> i).summaryStatistics().getSum());
        System.out.println("UpperCase----> " + stringList.stream().map(String::toUpperCase).toList());
        System.out.println("Sorting in Asending order----> " + integerList.stream().sorted().toList());
       getTheCountAndType("abhsiketest2345@gmail.com");
    }


    public static Set getCount(String str) {
        Set<Map.Entry<String, Long>> collect = Arrays.stream(str.split(""))
                .collect(Collectors.groupingBy(Function.identity(), TreeMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(s -> s.getValue() > 1)
                .collect(Collectors.toSet());
        return collect;
    }

    public static List<Integer> getEvenNumber(List<Integer> listInt) {
        return listInt.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
    }

    public static void getTheCountAndType(String str) {

        LinkedHashMap<Character, List<Integer>> map = IntStream.range(0, str.length())
                .boxed()
                .collect(Collectors.groupingBy(i -> str.charAt(i), LinkedHashMap::new, Collectors.toList()));

        map.forEach((ch,index)->{
           String type;
           if(Character.isDigit(ch))
               type="Character";
             else  if (Character.isLetter(ch))
                   type="Alphabat";
             else type="special Character";

            System.out.println(ch+" "+
                               index.size()+" "+
                               index+" "+
                               type
                              );
        });
    }

}

