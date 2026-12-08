package Problem_Solving.StreamApi.intStream;

import java.util.List;
import java.util.stream.IntStream;

public class Basics {
    public static void main(String[] args) {
        String name="vadivazhaki";

        IntStream intStream1=name.chars();
        System.out.println(intStream1);

        List<Character>vadivChars=name.chars()
                .mapToObj(c->(char)c)
                .toList();
        System.out.println("VadivChars:"+vadivChars);

        List<String> chars = name.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .toList();
        System.out.println("vadivString:"+chars);

        int sum = IntStream.rangeClosed(1, 10)
                .sum();

        System.out.println(sum);

        double average = IntStream.rangeClosed(1, 10)
                .average()
                .orElse(0);

        System.out.println(average);

        IntStream intStream = IntStream.of(10, 45, 23, 89, 12, 67);

        System.out.println("max:" + intStream.max().orElse(0));

        int[] numbers = {10, 20, 30, 40, 50};

        int min = IntStream.of(numbers)
                .min()
                .orElse(0);

        System.out.println(min);

        System.out.println();
        String str = "Java";

        str.chars()
                .mapToObj(c->(char)c)
                .forEach(System.out::println);

    }
}
