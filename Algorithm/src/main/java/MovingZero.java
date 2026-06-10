import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MovingZero {


    public static void main(String[] arg){
        int[] intArray = {0, 0, 0, 3, 2};

       /* int n = intArray.length;
        int pos =0;
        for( int i=0; i<n; i++){
            if(intArray[i] != 0){
                intArray[pos++] = intArray[i];
            }
        }
        while((pos > 0) && (pos < n )){
            intArray[pos] = 0;
            pos++;
        }
        for(int i=0; i<n; i++){
            System.out.println(intArray[i]);
        }*/
        movingZero();
    }

    static void movingZero(){
        int[] intArray = {0, 0, 0, 0, 0};
        List<Integer> intList  = Arrays.stream(intArray).filter(i-> i>0).boxed().toList();
        System.out.println("Result ::: ");
        List<Integer> resultList = new ArrayList<>();
        resultList.addAll(intList);
        while(resultList.size() < intArray.length){
            resultList.add(Integer.valueOf(0));
        }
        resultList.forEach( System.out::println);
    }
}
