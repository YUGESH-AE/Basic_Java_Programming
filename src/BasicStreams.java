import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BasicStreams {
    public static void main(String[] args) {

        String input = "Java Programming";
        System.out.println(reverseString(input));
    }

    //important
    public static String reverseString(String input){

        return IntStream
                .range(0,input.length())
                .mapToObj(i->input.charAt(input.length()-i-1))
                .map(String::valueOf)
                .collect(Collectors.joining());
    }

    //important
    public static Map<String, Long> countVowelsAndConsonants(String input){

        Map<Boolean, Long>booleanLongMap=input
                .chars()
                .mapToObj(c->(char)c)
                .collect(
                        Collectors.partitioningBy(BasicStreams::isVowel,Collectors.counting())
                );

        Map<String,Long>map=new HashMap<>();
        map.put("Vowels",booleanLongMap.get(true));
        map.put("Consonants",booleanLongMap.get(false));

        return map;
    }

    public static boolean isVowel(char c){
        return "aeiou".indexOf(c)!=-1;
    }

    public static Character highestFrequencyCharacter(String input){
        return input.chars()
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

    //important
    public static Map<Long, List<Character>> groupCharactersByFrequency(String input){
        return input
                .chars()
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

    //important
    public static boolean areAnagrams(String first, String second){
        String s1=first.chars()
                .mapToObj(c->(char)c)
                .map(String::valueOf)
                .collect(Collectors.joining());

        String s2=second.chars()
                .mapToObj(c->(char)c)
                .map(String::valueOf)
                .collect(Collectors.joining());

        return s1.equals(s2);
    }

    //important
    public static Set<Character> findCommonCharacters(String first, String second){
        Set<Character>set=first
                .chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.toCollection(LinkedHashSet::new));

        return second
                .chars()
                .mapToObj(c->(char)c)
                .filter(c->set.contains(c))
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    //important
    public static Set<Character> findCharactersInFirstNotSecond(
            String first, String second){
        Set<Character>set=second.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.toSet());

        return first.chars()
                .mapToObj(c->(char)c)
                .filter(c->!set.contains(c))
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    //important
    public static String findLongestWord(String sentence){
        return Arrays.stream(sentence.split(" "))
                .max(Comparator.comparing(String::length))
                .orElse(null);
    }


    //important
    public static Set<String> findDuplicateWords(String sentence){
        return Arrays.stream(sentence.split(" "))
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                ).entrySet()
                .stream()
                .filter(v->v.getValue()>1)
                .map(Map.Entry::getKey)
                .collect(
                        Collectors.toCollection(
                                LinkedHashSet::new
                        )
                );
    }

    //importnat
    public static List<String> sortWordsByLength(String sentence){
        return Arrays.stream(sentence.split(" "))
                .sorted(Comparator.comparing(String::length))
                .toList();
    }
    
}
