package Recursion;

public class smallestNumber {

	public static void main(String arg[]){
		int[] array = {12,99, -9, 88,-7};
		int size = 5;
		int small = smallNo(array,size-1);
		System.out.println("smallest number is "+ small);
 }
	
	
	public static int smallNo(int[] array, int size){
		int small = 0;
		if(size > 0){
			small = smallNo(array,size-1);
			if(array[size] < small)
				small = array[size];
		}
		else
			return array[size];	
		return small;
	}

}
