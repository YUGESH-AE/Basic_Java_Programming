package bnp;


import Linear_Data_structure.Array.ArrayList.Array;

import java.util.*;

public class Part_1 {
    public static void main(String[] args) {

//        String[] words = {
//                "eat", "tea", "tan", "ate", "nat", "bat"
//        };
//
//        System.out.println(groupAnagrams(words));

//        System.out.println(isArmstrongNumbers(1634));

        int[] arr = {10, 20, 30, 40, 50};
        int k = 2;
        arrayRotation(arr, k);

        int[] a = {1, 0, 0, 2, 3, 4, 5, 6};
        moveZeros(a);

        int[] a1 = {1, 3, 5, 7};
        int[] b1 = {2, 4, 6, 8};
        System.out.println(Arrays.toString(mergeTwoSortedArrays(a1,b1)));

        fibonacci(10);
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

        char[] chars = str.toCharArray();

        for (char c : chars) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> m : map.entrySet()) {
            if (m.getValue() == 1) {
                return m.getKey();
            }
        }
        return '*';

    }

    //important
    public static int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{-1, -1};

    }

    public static Character firstNonRepeating(String str) {

        Map<Character, Integer> map = new LinkedHashMap<>();

        for (int i = 0; i < str.length(); i++) {

            char c = str.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> m : map.entrySet()) {
            if (m.getValue() == 1) {
                return m.getKey();
            }
        }
        return '*';

    }

    public static Map<Integer, Long> frequencyOfElements(List<Integer> list) {
        Map<Integer, Long> map = new HashMap<>();
        for (Integer i : list) {
            map.put(i, map.getOrDefault(i, 0L) + 1);
        }
        return map;
    }

    public static boolean isArmstrongNumbers(int number) {
        int temp = number;
        int digits = String.valueOf(number).length();
        int arm = 0;

        while (number != 0) {
            int last = number % 10;
            arm = arm + (int) Math.pow(last, digits);
            number = number / 10;
        }
        if (arm == temp) {
            return true;
        }
        return false;
    }


    //important
    public static void arrayRotation(int[] arr, int k) {

        k = k % arr.length;

        for (int r = 0; r < k; r++) {
            int last = arr[arr.length - 1];

            for (int i = arr.length - 1; i > 0; i--) {
                arr[i] = arr[i - 1];
            }
            arr[0] = last;
        }
        System.out.println(Arrays.toString(arr));
    }


    private static void reverse(int[] arr, int start, int end) {

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    public static void rotate(int[] arr, int k) {

        int n = arr.length;

        k = k % n;

        // Reverse entire array
        reverse(arr, 0, n - 1);

        // Reverse first k elements
        reverse(arr, 0, k - 1);

        // Reverse remaining elements
        reverse(arr, k, n - 1);
    }

    public static void moveZeros(int[] a) {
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

        System.out.println(Arrays.toString(a));
    }

    public static int[] mergeTwoSortedArrays(int[] a, int[] b) {
        int[] temp = new int[a.length + b.length];
        int count = 0, first = 0, second = 0;

        while (first < a.length && second < b.length) {
            if (a[first] < b[second]) {
                temp[count++] = a[first];
                first++;
            } else {
                temp[count++] = b[second];
                second++;
            }
        }

        while (first < a.length) {
            temp[count++] = a[first];
            first++;
        }
        while (second < b.length) {
            temp[count++] = b[second];
            second++;
        }
        return temp;
    }

    public static void fibonacci(int n) {

        int first=0,second=1;

        for(int i=0;i<n;i++){
            System.out.print(first+" ");

            int next=first+second;
            first=second;
            second=next;
        }

    }
}

