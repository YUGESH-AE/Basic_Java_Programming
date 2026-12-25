import Linear_Data_structure.Array.ArrayList.Array;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

//        int[]a={1,2,3,4,5};
//        System.out.println(Arrays.toString(rotateK(a,2)));

        int[] a = {1, 3, 5, 7};
        int[] b = {2, 4, 6};
        System.out.println(Arrays.toString(mergeTwoSortedArray(a, b)));

        int[] zeros = {1, 0, 2, 0, 3, 0, 4, 0, 5};
        System.out.println(Arrays.toString(moveZerosToEnd(zeros)));

        int[] duplicates = {1, 1, 2, 3, 3, 4, 4, 5};
        System.out.println(Arrays.toString(removeDuplicates(duplicates)));

        List<String>list=new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");

        for(String l:list){
            if(l.equals("B")){
                list.remove("B");
            }
        }
        list.forEach(System.out::println);

    }


    public static int[] twoSum(int[] a, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < a.length; i++) {
            int sum = target - a[i];
            if (map.containsKey(sum)) {
                return new int[]{i, map.get(sum)};
            }
            map.put(a[i], i);
        }
        return new int[]{0, 0};
    }

    public static List<List<String>> groupAnagrams(List<String> words) {
        Map<String, List<String>> map = new HashMap<>();

        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);

            map.computeIfAbsent(Arrays.toString(chars), k -> new ArrayList<>())
                    .add(word);
        }

        return (List<List<String>>) map.values();
    }

    public static List<Integer> duplicateElements(List<Integer> list) {
        Map<Integer, Integer> map = new HashMap<>();

        for (Integer l : list) {
            map.put(l, map.getOrDefault(l, 0) + 1);
        }

        List<Integer> list1 = new ArrayList<>();
        for (Map.Entry<Integer, Integer> m : map.entrySet()) {
            if (m.getValue() > 1) {
                list.add(m.getKey());
            }
        }
        return list1;
    }

    public static String reverse(String s) {
        char[] c = s.toCharArray();
        int left = 0, right = s.length() - 1;
        while (left < right) {
            char temp = c[right];
            c[right] = c[left];
            c[left] = temp;
            left++;
            right--;
        }
        return new String(c);
    }

    public static String reverseEachWord(String s) {
        String[] strings = s.split(" ");
        StringBuilder sb = new StringBuilder();

        for (String ss : strings) {
            sb.append(reverse(ss)).append(" ");
        }

        return new String(sb);
    }

    public static boolean isArmstrong(int num) {

        int digit = String.valueOf(num).length();
        int original = num;
        int sum = 0;
        while (num > 0) {
            int rev = num / 10;
            sum += (int) Math.pow(rev, digit);
            num = num % 10;
        }
        return original == sum;
    }

    public static int[] rotateK(int[] a, int k) {

        k = k % a.length;
        for (int i = 0; i < k; i++) {
            int last = a[a.length - 1];
            for (int j = a.length - 1; j > 0; j--) {
                a[j] = a[j - 1];
            }
            a[0] = last;
        }
        return a;
    }

    public static int[] mergeTwoSortedArray(int[] a, int[] b) {
        int[] temp = new int[a.length + b.length];
        int count = 0, first = 0, second = 0;

        while (first < a.length && second < b.length) {
            if (a[first] < b[second]) {
                temp[count++] = a[first++];
            } else {
                temp[count++] = b[second++];
            }
        }
        while (first < a.length) {
            temp[count++] = a[first++];
        }
        while (second < b.length) {
            temp[count++] = b[second++];
        }
        return temp;
    }

    public static boolean isAnagram(String s1, String s2) {

        Map<Character, Integer> map = new HashMap<>();

        for (char c : s1.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (char c : s2.toCharArray()) {
            if (!map.containsKey(c)) {
                return false;
            }
            int count = map.get(c) - 1;
            if (count == 0) {
                map.remove(c);
            } else {
                map.put(c, count);
            }
        }
        return map.isEmpty();
    }

    public static String removeDuplicateCharacters(String str) {

        Set<Character> set = new LinkedHashSet<>();

        for (char c : str.toCharArray()) {
            set.add(c);
        }

        StringBuilder sb = new StringBuilder();

        for (Character c : set) {
            sb.append(c);
        }

        return sb.toString();
    }


    public static String findLongestWord(String sentence) {

        String[] words = sentence.split("\\s+");

        String longest = "";

        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        return longest.isEmpty() ? null : longest;
    }

    public static int[] moveZerosToEnd(int[] a) {
        int left = 0, right = 0;

        while (right < a.length) {
            if (a[right] != 0) {
                int temp = a[right];
                a[right] = a[left];
                a[left] = temp;
                left++;
            }
            right++;
        }
        return a;
    }

    public static int[] removeDuplicates(int[] arr) {

        int left = 0, right = 0;

        while (right < arr.length) {
            if (arr[left] != arr[right]) {
                left++;
                int temp = arr[right];
                arr[right] = arr[left];
                arr[left] = temp;

            }
            right++;
        }
        return arr;
    }

    public static Map<String, Long> countVowelsAndConsonants(String value) {

        Map<Boolean, Long> map = value.toLowerCase()
                .chars()
                .mapToObj(c -> (char) c)
                .filter(Character::isLetter)
                .collect(
                        Collectors.partitioningBy(
                                Main::isVowel,
                                Collectors.counting()
                        )
                );
        Map<String, Long> map1 = new HashMap<>();
        map1.put("Vowels", map.get(true));
        map1.put("consonants", map.get(false));
        return map1;
    }

    public static boolean isVowel(char ch) {
        return "aeiou".indexOf(ch) != -1;
    }

    public static Map<Boolean, List<Integer>> separateEvenAndOdd(
            List<Integer> numbers) {

        return numbers.stream()
                .collect(
                        Collectors.partitioningBy(
                                n -> n % 2 == 0
                        )
                );
    }

    public static Map<Long, List<Character>> groupCharacterByOccurances(String value) {
        return value.chars()
                .mapToObj(c -> (char) c)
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

