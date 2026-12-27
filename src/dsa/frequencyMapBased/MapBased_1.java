package dsa.frequencyMapBased;

import java.util.*;

public class MapBased_1 {
    public static void main(String[] args) {

    }
    public static Map<Integer, Integer> countFrequency(int[] arr) {

        Map<Integer,Integer>map=new HashMap<>();

        for(int i:arr){
            map.put(i,map.getOrDefault(i,0)+1);
        }

        return map;
    }

    public static Set<Integer> findDuplicates(int[] arr) {

        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();

        for (int i : arr) {
            if (!seen.add(i)) {
                duplicates.add(i);
            }
        }

        return duplicates;
    }

    public static Set<Character> findDuplicateCharacters(String str) {

        Set<Character>seen=new HashSet<>();
        Set<Character>duplicates=new LinkedHashSet<>();

        for (char c:str.toCharArray()){
            if(!seen.add(c)){
                duplicates.add(c);
            }
        }
        return duplicates;
    }

    public static Map<Character, Integer> characterFrequency(String str) {

        Map<Character,Integer>map=new LinkedHashMap<>();

        for(char c:str.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        return map;
    }

    public static Character firstNonRepeatingCharacter(String str) {
        Map<Character,Integer>map=new LinkedHashMap<>();

        for(char c:str.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }

        for(Map.Entry<Character,Integer>m:map.entrySet()){
            if(m.getValue()==1){
                return m.getKey();
            }
        }
        return null;
    }

    public static Set<Character> findNonRepeatingCharacters(String str) {

        Set<Character>set=new HashSet<>();
        Map<Character,Integer>map=new LinkedHashMap<>();

        for(char c:str.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }

        for(Map.Entry<Character,Integer>m:map.entrySet()){
            if(m.getValue()==1){
                set.add(m.getKey());
            }
        }
        return set;
    }

    public static int mostFrequentElement(int[] arr) {

        Map<Integer,Integer>map=new HashMap<>();

        for(int i:arr){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        int maxKey=Integer.MIN_VALUE;
        int maxvalue=Integer.MIN_VALUE;

        for(Map.Entry<Integer,Integer>m:map.entrySet()){
            if(m.getValue()>maxvalue){
                maxvalue=m.getValue();
                maxKey=m.getKey();
            }
        }
        return maxKey;
    }

    public static int leastFrequentElement(int[] arr) {
        Map<Integer,Integer>map=new HashMap<>();

        for(int i:arr){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        int minKey=Integer.MAX_VALUE;
        int minvalue=Integer.MAX_VALUE;

        for(Map.Entry<Integer,Integer>m:map.entrySet()){
            if(m.getValue()<minvalue){
                minvalue=m.getValue();
                minKey=m.getKey();
            }
        }
        return minKey;
    }
    public static Map<String, Integer> wordFrequency(String[] words) {

        Map<String,Integer>map=new LinkedHashMap<>();

        for (String s:words){
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        return map;
    }
    public static boolean areAnagrams(String s1, String s2) {

        Map<Character,Integer>map=new HashMap<>();
        for(char c1:s1.toCharArray()){
            map.put(c1,map.getOrDefault(c1,0)+1);
        }

        for(char c2:s2.toCharArray()){
            if(!map.containsKey(c2)){
                return false;
            }else{
                int count=map.get(c2)-1;
                if(count==0){
                    map.remove(c2);
                }else{
                    map.put(c2,count);
                }
            }
        }
        return map.isEmpty();
    }
}
