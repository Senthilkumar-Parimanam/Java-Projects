package SmallProblem;

import java.util.HashSet;

//Having an array of integers and a number X, find all pairs of integers in the array 
//which have difference equal to the number X.
public class FindPair {

		
	
	public static void main(String arg[]){
	
		int[] listOfNumber = {15,30,9,20,7,14,26};
		int diffNumber = 5;
		
		HashSet<Integer> hashSet= new HashSet<Integer>();
		int length  = listOfNumber.length;
		for(int i=0; i< length; i++){
			if(diffNumber > listOfNumber[i])
					hashSet.add(diffNumber-listOfNumber[i]);
			else
				hashSet.add(listOfNumber[i]-diffNumber);
		}
		
		for(int i=0 ;i <length; i++){
			if(hashSet.contains(new Integer(listOfNumber[i]))){
				System.out.println(" The Pair is :"+ (listOfNumber[i]+ diffNumber)+","+ listOfNumber[i] );
			}
		}
		
		
		
		
		
		
		
		
	}
	
	
}
