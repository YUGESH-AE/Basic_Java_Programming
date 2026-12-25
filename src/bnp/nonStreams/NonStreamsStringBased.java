package bnp.nonStreams;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class NonStreamsStringBased {

    public static void main(String[] args) {

        String[]strings={"flower","flow","flight"};
        System.out.println(longestCommonPrefix(strings));
    }

    public static int longestSubstring(String str){
        int left=0;
        int max=0;
        Set<Character> set=new HashSet<>();

        for(int right=0;right<str.length();right++){
            char current=str.charAt(right);

            if(set.contains(current)){
                set.remove(str.charAt(left));
                left++;
            }
            set.add(current);
            max=Math.max(max,right-left+1);
        }
        return max;
    }
     public static String reverseString(String str){

       int left=0,right=str.length()-1;

       char[]chars=str.toCharArray();
       while (left<right){
           char temp=chars[right];
           chars[right]=chars[left];
           chars[left]=temp;
           left++;
           right--;
       }
       return new String(chars);

    }

    public static boolean isPalindrome(String str){
        String reverse=reverseString(str);

        return reverse.equals(str);
    }

    public static boolean isAnagram(String str1, String str2){
        Map<Character,Integer>map=new HashMap<>();
        char[]c1=str1.toCharArray();
        for(char s:c1){
            map.put(s,map.getOrDefault(s,0)+1);
        }

        char[]c2=str2.toCharArray();
        for(char s:c2){
            if(!map.containsKey(s)){
                return false;
            }
            int count=map.get(s)-1;
            if(count==0){
                map.remove(s);
            }else{
                map.put(s,count);
            }
        }
        return map.isEmpty();
    }

    public static Character firstNonRepeatingCharacter(String str){
        Map<Character,Integer>map=new LinkedHashMap<>();
        char[]c=str.toCharArray();

        for(char i:c){
            map.put(i,map.getOrDefault(i,0)+1);
        }

        for(Map.Entry<Character,Integer>m:map.entrySet()){
            if(m.getValue()==1){
                return m.getKey();
            }
        }
        return '*';
    }

    public static Character firstRepeatingCharacter(String str){
        Map<Character,Integer>map=new LinkedHashMap<>();
        char[]c=str.toCharArray();

        for(char i:c){
            map.put(i,map.getOrDefault(i,0)+1);
        }

        for(Map.Entry<Character,Integer>m:map.entrySet()){
            if(m.getValue()>1){
                return m.getKey();
            }
        }
        return '*';
    }
    public static Map<Character, Integer> countCharacters(String str){
        Map<Character,Integer>map=new HashMap<>();

        char[]c=str.toCharArray();
        for(char i:c){
            map.put(i, map.getOrDefault(i,0)+1);
        }
        return map;
    }

    public static String removeDuplicateCharacters(String str){
        Set<Character>set=new LinkedHashSet<>();
        char[]c=str.toCharArray();
        for(char i:c){
            set.add(i);
        }

        StringBuilder sb = new StringBuilder();

        for (Character cc : set) {
            sb.append(cc);
        }

        return sb.toString();
    }

     public static boolean containsOnlyDigits(String str) {

        char[]c=str.toCharArray();
        for(char i:c){
            if(!Character.isDigit(i)){
                return false;
            }
        }
        return true;
    }

     public static String reverseEachWord(String sentence) {

        String[]word=sentence.split(" ");
        StringBuilder sb=new StringBuilder();
        for(String s:word){
            sb.append(reverseString(s)).append(" ");
        }

        return sb.toString();
    }

    public static String longestWord(String str){
        String[]strings=str.split(" ");
        String longest="";

        for(String s:strings){
            if(s.length()>longest.length()){
                longest=s;
            }
        }
        return longest;
    }

    public static boolean isRotation(String s1,String s2){

        if(s1==null||s2==null){
            return false;
        }
        if(s1.length()!=s2.length()){
            return false;
        }

        String combined=s1+s1;

        return combined.contains(s2);
    }

    public static String longestCommonPrefix(String[] arr) {

        StringBuilder prefix = new StringBuilder();

        for (int i = 0; i < arr[0].length(); i++) {

            char current = arr[0].charAt(i);

            for (int j = 1; j < arr.length; j++) {

                if (i >= arr[j].length() ||
                        arr[j].charAt(i) != current) {

                    return prefix.toString();
                }
            }

            prefix.append(current);
        }

        return prefix.toString();
    }
}
