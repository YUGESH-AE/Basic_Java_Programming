package bnp.streams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class stringBasedStreams {

    public static void main(String[] args) {

        System.out.println(removeDuplicateCharacters("programming"));
    }

    public static String reverseAString(String value){
        return IntStream.range(0,value.length())
                .mapToObj(i->value.charAt(value.length()-1-i))
                .map(String::valueOf)
                .collect(Collectors.joining());

    }

    public static Character firstNonRepatedCharacter(String value){
        return value.chars()
                .mapToObj(c->(char)c)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                LinkedHashMap::new,
                                Collectors.counting()
                        )
                ).entrySet()
                .stream()
                .filter(n->n.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse('*');
    }

    public static Character firstRepeatedCharacter(String value){
        return value.chars()
                .mapToObj(c->(char)c)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                LinkedHashMap::new,
                                Collectors.counting()
                        )
                ).entrySet()
                .stream()
                .filter(m->m.getValue()>1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse('*');
    }

    public static Map<Character, Long> countCharacterOccurrences(String value){
        return value.chars()
                .mapToObj(c->(char)c)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                );
    }

    public static Character findMostFrequentCharacter(String value){
        return value.chars()
                .mapToObj(c->(char)c)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                ).entrySet()
                .stream()
                .max(Comparator.comparing(Map.Entry::getValue))
                .map(Map.Entry::getKey)
                .orElse('*');
    }

    public static String removeDuplicateCharacters(String value){
        return Arrays.stream(value.split(""))
                .distinct()
                .collect(Collectors.joining());
    }


    //important
    public static boolean areAnagrams(String first, String second) {

        if (first == null || second == null ||
                first.length() != second.length()) {
            return false;
        }

        Map<Integer, Long> firstFrequency = first.toLowerCase()
                .chars()
                .boxed()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        Map<Integer, Long> secondFrequency = second.toLowerCase()
                .chars()
                .boxed()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        return firstFrequency.equals(secondFrequency);
    }

    public static List<Character> findDuplicateCharacters(String value) {

        return value.chars()
                .mapToObj(c->(char)c)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                ).entrySet()
                .stream()
                .filter(v->v.getValue()>1)
                .map(Map.Entry::getKey)
                .toList();
    }

    public static List<Character> findUniqueCharacters(String value) {


        return value.chars()
                .mapToObj(c->(char)c)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                ).entrySet()
                .stream()
                .filter(v->v.getValue()==1)
                .map(Map.Entry::getKey)
                .toList();
    }

    public static Character findMinimumOccurringCharacter(String value) {


        return value.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                )).entrySet()
                .stream()
                .min(Comparator.comparing(Map.Entry::getValue))
                .map(Map.Entry::getKey)
                .orElse('*');
    }

    //important
    public static Map<String, Long> countVowelsAndConsonants(String value) {

        Map<Boolean, Long> result = value.toLowerCase()
                .chars()
                .mapToObj(c -> (char) c)
                .filter(Character::isLetter)
                .collect(Collectors.partitioningBy(
                        stringBasedStreams::isVowel,
                        Collectors.counting()
                ));

        Map<String, Long> counts = new LinkedHashMap<>();
        counts.put("Vowels", result.get(true));
        counts.put("Consonants", result.get(false));

        return counts;
    }

    public static boolean isVowel(char c) {
        return "aeiou".indexOf(c) != -1;
    }

    public static Character findCharacterWithHighestFrequency(String value) {

        return value.chars()
                .mapToObj(c->(char)c)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                ).entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse('*');
    }

    //important
    public static Map<Long, List<Character>> groupCharactersByOccurrence(String value) {

        return value.chars()
                .mapToObj(c->(char)c)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                ).entrySet()
                .stream()
                .collect(
                        Collectors.groupingBy(
                                Map.Entry::getValue,
                                Collectors.mapping(
                                        Map.Entry::getKey,
                                        Collectors.toList()
                                )
                        )
                );
    }
}
