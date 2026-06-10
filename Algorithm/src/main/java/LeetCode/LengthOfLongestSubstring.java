package LeetCode;

import java.util.HashSet;
import java.util.OptionalInt;

public class LengthOfLongestSubstring {



    public static void main(String[] strArray){
        String s = "dvdf";
        NonRepetitiveSubString object = new NonRepetitiveSubString();
        object.lengthOfLongestSubstring(s);
    }

    public int lengthOfLongestSubstring(String s) {
        if (s == null) {
            return 0;
        }
        char[] charOfSt = s.toCharArray();
        int length = charOfSt.length;
        if (length <= 1) {
            return length;
        }
        HashSet<StringBuilder> finalResultSet = new HashSet();
        int start = 0, end = 0;
        for (int i = 0; i < length; i++) {

        }
        return  0;
    }

}
