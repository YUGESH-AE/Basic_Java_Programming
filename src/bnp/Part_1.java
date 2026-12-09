package bnp;

import Linear_Data_structure.Array.ArrayList.Array;

import java.util.*;

public class Part_1 {
    public static void main(String[] args) {

        String[] words = {
                "eat", "tea", "tan", "ate", "nat", "bat"
        };

        System.out.println(groupAnagrams(words));
    }


    public static Map<String, List<String>> groupAnagrams(
            String[] words) {

        Map<String, List<String>> map = new HashMap<>();

        for (String word : words) {

            // Convert word into character array
            char[] chars = word.toCharArray();

            // Sort characters
            Arrays.sort(chars);

            // Convert sorted characters back to String
            String key = new String(chars);

            // Add original word to corresponding key
            map.computeIfAbsent(key, k -> new ArrayList<>())
                    .add(word);
        }

        return map;
    }

    public static List<Integer> findDuplicateElement(List<Integer> list) {

        Set<Integer> set = new HashSet<>();
        List<Integer> duplicates = new ArrayList<>();

        for (Integer i : list) {
            if (!set.add(i)) {
                duplicates.add(i);
            }
//            //If you want each duplicate only once, use another condition:
//            if (!set.add(i) && !duplicates.contains(i)) {
//                duplicates.add(i);
//            }
        }

        return duplicates;
    }

    public static Character firstNonRepatingCharacter(String str) {
        Map<Character, Integer> map = new LinkedHashMap<>();

        char[]chars=str.toCharArray();

        for(char c:chars){
            map.put(c,map.getOrDefault(c,0)+1);
        }

        for(Map.Entry<Character,Integer>m:map.entrySet()){
            if(m.getValue()==1){
                return m.getKey();
            }
        }
        return '*';

    }

}

