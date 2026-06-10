package Sorting;

import java.util.ArrayList;

public class BubbleSort {

	
	public static void main(String[] args) {
		
		int[] a = {8,14,10,5,1,7};
		int n = a.length;
		int m = n;
		int temp;
		for(int i=0 ;i< n-1; i++,--m) {
			for(int j=0; j< m-1; j++ ) {
				if(a[j] > a[j+1]) {
					temp = a[j];
					a[j] = a[j+1];
					a[j+1] = temp;
				}
			}
		}
	for(int i=0; i<n; i++)
		System.out.println(a[i]);
	
	ArrayList b ;
	

		
	}
	
	
}
