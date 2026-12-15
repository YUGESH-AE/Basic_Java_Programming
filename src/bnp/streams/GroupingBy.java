package bnp.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class GroupingBy {
   public static void main(String[] args) {

    }

    public static Map<Integer, Long> countIntegerFrequency(
            List<Integer> numbers) {

        return numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

    }

    public static Map<String, Long> countWordFrequency(String sentence) {

       return Arrays.stream(sentence.split(" "))
               .collect(
                       Collectors.groupingBy(
                               Function.identity(),
                               Collectors.counting()
                       )
               );
    }

    public static Map<Integer, Long> findDuplicatesWithCount(
            List<Integer> numbers) {

        return numbers.stream()
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                )
                .entrySet()
                .stream()
                .filter(n->n.getValue()>1)
                .collect(
                        Collectors.toMap(
                                Map.Entry::getKey,
                                Map.Entry::getValue
                        )
                );
    }

    public static Map<Integer, List<String>> groupStringsByLength(
            List<String> words) {

        return words.stream()
                .collect(Collectors.groupingBy(String::length));
    }

    public static Map<Boolean, List<Integer>> groupEvenAndOdd(
            List<Integer> numbers) {

        return numbers.stream()
                .collect(Collectors.partitioningBy(n->n%2==0));
    }

    //important
    public static Integer findMostFrequentNumber(List<Integer> numbers) {

        return numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(0);
    }

    public static Integer findLeastFrequentNumber(List<Integer> numbers) {

        return numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .stream()
                .min(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(0);
    }

    public static Map<Character, List<String>> groupStringsByFirstCharacter(
            List<String> words) {

        return words.stream()
                .collect(
                        Collectors.groupingBy(
                                w->w.charAt(0)
                        )
                );
    }

    public static List<Integer> findElementsOccurringExactlyTwice(
            List<Integer> numbers) {

        return numbers.stream()
                .collect(
                        Collectors.groupingBy(Function.identity(),Collectors.counting())
                )
                                .entrySet()
                                .stream()
                                .filter(n->n.getValue()==2)
                                .map(Map.Entry::getKey)
                                .toList();

    }

    public static List<Integer> findElementsOccurringOnce(
            List<Integer> numbers) {

        return numbers.stream()
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                ).entrySet()
                .stream()
                .filter(n->n.getValue()==1)
                .map(Map.Entry::getKey)
                .toList();
    }


}
