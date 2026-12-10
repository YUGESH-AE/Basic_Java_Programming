package bnp;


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

     //important
    public static int[] twoSum(int[] nums, int target) {

       Map<Integer,Integer> map=new HashMap<>();
       for(int i=0;i<nums.length;i++){
           int complement=target-nums[i];
           if(map.containsKey(complement)) {
               return new int[]{map.get(complement), i};
           }
               map.put(nums[i],i);
       }
       return new int[]{-1,-1};

    }

    public static Character firstNonRepeating(String str) {

        Map<Character,Integer>map=new LinkedHashMap<>();

        for(int i=0;i<str.length();i++){

            char c=str.charAt(i);
            map.put(c,map.getOrDefault(c,0)+1);
        }
        for(Map.Entry<Character,Integer> m:map.entrySet()){
            if(m.getValue()==1){
                return m.getKey();
            }
        }
        return '*';

    }

     public static Map<Integer,Long>frequencyOfElements(List<Integer>list){
        Map<Integer,Long>map=new HashMap<>();
        for(Integer i:list){
            map.put(i,map.getOrDefault(i,0L)+1);
        }
        return map;
    }

}

