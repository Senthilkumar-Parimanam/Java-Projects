package zoho;

import java.util.Collections;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class RemoveVowels {


    public static void main(String[] arg){

        anotherApproach();

    }


    public static void myApproach(){
        String input = "compuuiter";
        System.out.println(" the input :: "+ input);
        char[] chars = input.toCharArray();
        int n = chars.length;
        StringBuilder result = new StringBuilder();
        Set<Character> vowels =  Set.of('a', 'e', 'i','o', 'u');
        boolean prviousFlag = false;
        for(int i=0; i <n ; i++ ){
            if(vowels.contains(chars[i])){
                result.append(chars[i]);
                int j= i+1, count=0;
                for (; j < n; j++){
                    if (vowels.contains(chars[j])){
                        result.append(chars[j]);
                        ++count;
                    }else {
                        if(count== 0) {
                            result.deleteCharAt(result.length() - 1);
                        }
                        result.append(chars[j]);
                        i =j;
                        break;
                    }
                }//inner for loop
            }else {
                result.append(chars[i]);
            }
        } //outer for loop
        System.out.println(" the result :: "+ result);
    }


    public static void anotherApproach(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String input = sc.nextLine();
        StringBuilder output = new StringBuilder();

        int n = input.length();
        for (int i = 0; i < n; i++) {
            char ch = input.charAt(i);

            if (!isVowel(ch)) {
                output.append(ch);
            } else {
               boolean prevVowel = (i > 0 && isVowel(input.charAt(i - 1)));
                boolean nextVowel = (i < n - 1 && isVowel(input.charAt(i + 1)));

                if (prevVowel || nextVowel) {
                    output.append(ch);
                }


            }
        }

        System.out.println("Output: " + output.toString());
    }

    static boolean isVowel(char ch) {
        ch = Character.toLowerCase(ch);
        return (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u');
    }


}
