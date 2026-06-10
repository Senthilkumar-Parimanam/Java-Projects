package Recursion;

public class Factorial {

	
	public static void main(String[] arg) {
		
		System.out.println("Factorial is :  "+ fact(5));
		
	}
	
	public static int fact(int n) {
	int result = 0;	
		if(n == 1)
			return 1;
		else {
			result = n * fact(n-1);
		}
		
		return result;
		
		
	}
	
}
