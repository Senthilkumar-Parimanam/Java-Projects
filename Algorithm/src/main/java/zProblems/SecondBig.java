package zProblems;

import java.util.Arrays;

public class SecondBig {

    public static void main(String[] arg){
        int[] intArray = {4, 8, 22, -4, 31, 22,31};
        int firstBig, secondBig;
        firstBig = secondBig = intArray[0];
        for( int i =1, n = intArray.length; i < n; i++){
            if(firstBig == intArray[i]){
                continue;
            }
            if(firstBig < intArray[i]){
                secondBig = firstBig;
                firstBig = intArray[i];
            } else if (secondBig < intArray[i]) {
                        secondBig = intArray[i];
            }
        }
        System.out.println(" Second Big :: "+ secondBig);




    }
}
