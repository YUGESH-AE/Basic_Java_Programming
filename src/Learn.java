import Linear_Data_structure.Array.ArrayList.Array;
import Linear_Data_structure.comparableAndComparator.Employee;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Learn {
    public static void main(String[] args) {

        int[] arr = {1,2,0,0,3,4,0,7,0,9};
      moveZeros(arr);

    }


   public static boolean isPalindrome(String s){
        int left=0,right=s.length()-1;

        while (left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
   }

   public static boolean twoSum(int[]a,int target){
        int left=0,right=a.length-1;
        while (left<right){
            int sum=a[left]+a[right];
            if(sum==target){
                return true;
            } else if (sum>target) {
                right--;
            } else if (sum<target) {
                left++;
            }
        }
        return false;
   }

   public static void removeDuplicatesFromSorted(int[]a){
        int left=0,right=0;

        while (right<a.length){
            if(a[left]!=a[right]){
                left++;
                int temp=a[left];
                a[left]=a[right];
                a[right]=temp;
            }
            right++;
        }
       System.out.println(Arrays.toString(a));
       System.out.println("length:"+( left+1));
   }

   public static void moveZeros(int[]a){
        int left=0,right=0;
        while (right<a.length){
            if(a[right]!=0){
                int temp=a[left];
                a[left]=a[right];
                a[right]=temp;
                left++;
            }
            right++;
        }
       System.out.println(Arrays.toString(a));
   }











}


