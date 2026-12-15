package bnp.streams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class NumberBasedStreams {
    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(25, 100, 45, 120, 15, 300);

        System.out.println(findFirstNumberStartingWithOne(numbers));
    }


    public static Map<String, List<Integer>> findEvenAndOddNumbers(List<Integer> numbers) {

        Map<Boolean,List<Integer>>map=numbers
                .stream()
                .collect(
                        Collectors.partitioningBy(
                                n->n%2==0
                        )
                );

        Map<String,List<Integer>>oddEvenMap=new HashMap<>();
        oddEvenMap.put("Even",map.get(true));
        oddEvenMap.put("odd",map.get(false));
        return oddEvenMap;
    }

    public static List<Integer> findDuplicateNumbers(List<Integer> numbers) {

        return numbers.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                )).entrySet()
                .stream()
                .filter(m->m.getValue()>1)
                .map(Map.Entry::getKey)
                .toList();
    }

    public static List<Integer> findUniqueNumbers(List<Integer> numbers) {


        return numbers.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                )).entrySet()
                .stream()
                .filter(m->m.getValue()==1)
                .map(Map.Entry::getKey)
                .toList();
    }

    //important
    public static Integer findMaximumNumber(List<Integer> numbers) {

        return numbers.stream()
                .max(Integer::compareTo)
                .orElse(0);
    }

    //important
    public static Integer findMinimumNumber(List<Integer> numbers) {

        return numbers.stream()
                .min(Integer::compareTo)
                .orElse(0);
    }

    //important
    public static Integer findSecondHighestNumber(List<Integer> numbers) {

        return numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(0);
    }

    //important
    public static Integer findSecondLowestNumber(List<Integer> numbers) {

        return numbers.stream()
                .distinct()
                .sorted()
                .skip(1)
                .findFirst()
                .orElse(0);
    }

    //important
    public static Integer findSumOfNumbers(List<Integer> numbers) {

        return numbers.stream()
                .reduce(0,Integer::sum);
    }
    //important
    public static Integer findSumOfNumbers2(List<Integer> numbers) {

        return numbers.stream()
                .collect(Collectors.summingInt(Integer::intValue));
    }
    //important
    public static Integer findSumOfNumbers3(List<Integer> numbers) {

        return numbers.stream().mapToInt(Integer::intValue).sum();
    }

    //important
    public static Double findAverageOfNumbers(List<Integer> numbers) {

        return numbers.stream()
                .collect(Collectors.averagingDouble(Integer::doubleValue));
    }
    //important
    public static Double findAverageOfNumbers2(List<Integer> numbers) {
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);
    }

    public static List<Integer> sortNumbersAscending(List<Integer> numbers) {

        return numbers.stream()
                .sorted()
                .toList();
    }

    public static List<Integer> sortNumbersDescending(List<Integer> numbers) {

        return numbers.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
    }
    //important
    public static Integer findFirstNumberStartingWithOne(List<Integer> numbers) {

        return numbers.stream()
                .map(String::valueOf)
                .filter(s->s.startsWith("1"))
                .map(Integer::valueOf)
                .findFirst()
                .orElse(0);
    }

    //important
    public static List<Integer> findNumbersStartingWithDigit(
            List<Integer> numbers, int digit) {

        return numbers.stream()
                .map(String::valueOf)
                .filter(s->s.startsWith(String.valueOf(digit)))
                .map(Integer::valueOf)
                .toList();
    }

    //important
    public static Integer sumOfEvenNumbers(List<Integer> numbers) {

        return numbers.stream()
                .filter(n->n%2==0)
                .mapToInt(Integer::intValue)
                .sum();
    }

    public static Integer sumOfOddNumbers(List<Integer> numbers) {

        return numbers.stream()
                .filter(n->n%2!=0)
                .mapToInt(Integer::intValue)
                .sum();
    }

    public static Map<Boolean, List<Integer>> partitionEvenAndOdd(
            List<Integer> numbers) {

        return numbers.stream()
                .collect(
                        Collectors.partitioningBy(
                                n->n%2==0
                        )
                );
    }

    //important
    public static List<Integer> findTopThreeHighestNumbers(
            List<Integer> numbers) {

        return numbers.stream()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .toList();
    }

    public static List<Integer> findTopThreeLowestNumbers(
            List<Integer> numbers) {

        return numbers.stream()
                .sorted()
                .limit(3)
                .toList();
    }

    public static List<Integer> findCommonElements(
            List<Integer> list1, List<Integer> list2) {

        return list1.stream()
                .filter(list2::contains)
                .distinct()
                .toList();
    }
    public static List<Integer> findNumbersWithMultipleOccurrences(
            List<Integer> numbers) {

        return numbers
                .stream()
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                LinkedHashMap::new,
                                Collectors.counting()
                        )
                ).entrySet()
                .stream()
                .filter(n->n.getValue()>1)
                .map(Map.Entry::getKey)
                .toList();
    }
}
