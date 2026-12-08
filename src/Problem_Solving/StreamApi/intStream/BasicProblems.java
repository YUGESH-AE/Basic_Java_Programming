package Problem_Solving.StreamApi.intStream;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class BasicProblems {

    public static void main(String[] args) {

        String str = "Java123Stream";
        printOnlyDigits(str);

        String value = "Java123Stream456";
        countDigitsInString(value);
    }

    public static void printOnlyDigits(String value){
        value.chars()
                .mapToObj(c->(char)c)
                .filter(Character::isDigit)
                .forEach(System.out::println);
    }

    public static void countDigitsInString(String value){
        long count=value.chars()
                .mapToObj(c->(char)c)
                .filter(Character::isDigit)
                .count();
        System.out.println(count);
    }

    public static void countLetters(String value){
        long count=value.chars()
                .mapToObj(c->(char)c)
                .filter(Character::isAlphabetic)
                .count();
        System.out.println(count);
    }

    public static void countUpperCase(String value){
        long count=value.chars()
                .filter(Character::isUpperCase)
                .count();
        System.out.println(count);
    }

    public static void isSpecialCase(String value) {
        long count = value.chars()
                .filter(c -> !Character.isAlphabetic(c) && !Character.isDigit(c) && !Character.isWhitespace(c))
                .count();
    }

    public static void characterFrequency(String value){
        Map<Character,Long> map=
                value.chars()
                        .mapToObj(c->(char)c)
                        .collect(
                                Collectors.groupingBy(
                                        Function.identity(),
                                        Collectors.counting()
                                )
                        );
        System.out.println(map);
    }

    public static void duplicateCharacters(String value){
        Map<Character,Long>map=value.chars()
                .mapToObj(c->(char)c)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                ).entrySet()
                .stream()
                .filter(c->c.getValue()>1)
                .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));
    }

    public static Character firstNonRepatingCharacter(String value){
        return value.chars()
                .mapToObj(c->(char)c)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                LinkedHashMap::new,
                                Collectors.counting()
                        )
                ).entrySet()
                .stream().filter(c->c.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse('*');
    }

    public static Character firstRepatingCharacter(String value){
        return value.chars()
                .mapToObj(c->(char)c)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                LinkedHashMap::new,
                                Collectors.counting()
                        )
                ).entrySet()
                .stream().filter(c->c.getValue()>1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse('*');
    }

    public static void characterWithoutSpace(String value){
        Map<Character,Long>map=value
                .chars()
                .mapToObj(c->(char)c)
                .filter(Character::isAlphabetic)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));
        System.out.println(map);
    }

    public static void StringToStreamOfWords(String value){
        Map<String,Long>map= Arrays.stream(value.split(" "))
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                );
        System.out.println(map);
    }

    public static Map<String,Long> duplicateWords(String value){
        return Arrays.stream(value.split(" "))
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                ).entrySet()
                .stream()
                .filter(c->c.getValue()>1)
                .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));

    }
}
