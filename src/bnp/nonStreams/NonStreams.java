package bnp.nonStreams;

import java.util.HashSet;
import java.util.Set;

public class NonStreams {

    public static void main(String[] args) {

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
}
