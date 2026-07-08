import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Demo {


    public static void main(String[] args) {

        getDuplicate("Banglore is good city Banglore is ");
        checkDuplicates("Banglore is good city Banglore is");
        int [] num={8,2,6,4};
        findPair(num);
    }

    public static void getDuplicate(String s) {

        List<Map.Entry<String, Long>> collect = Arrays.stream(s.split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
                .filter(e -> e.getValue() > 1).collect(Collectors.toList());
        System.out.println(collect);
    }

    public static void checkDuplicates(String s) {
        String[] split = s.split(" ");
        Map<String, Integer> map = new HashMap<>();
        for (String str : split) {
            if (str != " ") {

                if (map.containsKey(str)) {
                    map.put(str, map.get(str) + 1);
                } else {
                    map.put(str, 1);
                }
            }

        }
        System.out.println(map);

    }
    public static void findPair(int [] num) {


        for(int i=0; i<num.length;i++) {
            for(int j=1;j<num.length;j++) {
                if(num[i] + num[j]==10) {
                    System.out.println("pair("+num[i]+","+num[j]+")");
                }
            }
        }
    }

}
