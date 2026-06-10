package LeetCode;

/*
* Example 1:

Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.

Example 2:

Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.

Example 3:

Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.

* */


import java.util.HashSet;
import java.util.OptionalInt;

public class NonRepetitiveSubString {


    public static void main(String[] strArray){
        String s = "dvdf";
        NonRepetitiveSubString object = new NonRepetitiveSubString();
        object.lengthOfLongestSubstring(s);
    }

    public int lengthOfLongestSubstring(String s) {
        if(s == null){
            return 0;
        }
        char[] charOfSt = s.toCharArray();
        int length = charOfSt.length;
        if(length <= 1 ){
            return length;
        }
        HashSet<StringBuilder> finalResultSet = new HashSet();
        for( int k=0; k<length; k++){
            HashSet<String> runnerSet = new HashSet<>();
            StringBuilder runnerSt = new StringBuilder(String.valueOf(charOfSt[k]));
            runnerSet.add(runnerSt.toString());
            for(int i=k; i < length; i++){
                if(!(runnerSet.contains(String.valueOf(charOfSt[i])))){
                    runnerSet.add(String.valueOf(charOfSt[i]));
                    runnerSt.append(String.valueOf(charOfSt[i]));
                }else{
                    finalResultSet.add(runnerSt);
                    runnerSt = new StringBuilder(String.valueOf(charOfSt[i]));
                    runnerSet = new HashSet<>();
                    runnerSet.add(runnerSt.toString());
                }
            }
            if(!runnerSt.isEmpty()) {
                finalResultSet.add(runnerSt);
            }
        }


        finalResultSet.stream().forEach(st -> {
            System.out.println(" Result :: "+ st);
        });
        OptionalInt max = finalResultSet.stream().mapToInt(st->st.length()).max();
        System.out.println(" Max :: "+ max.orElse(0));
        return max.orElse(0);
    }


}
