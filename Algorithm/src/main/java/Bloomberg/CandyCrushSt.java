package Bloomberg;

/*
Remove 3 or more consecutive characters from a string, repeat until there are no more.
eg.
ABCCCCBBA => ABBBA => AA

*/

public class CandyCrushSt {
	
	
	public static void main(String[] arg) {
		
		//String candySt = "ABCCCCBBA";  // working fine
		String candySt = "AABBCC";  // wont work.. need to correct
		char[] input = candySt.toCharArray();
		int inputLen = input.length;
		
		char[] stackSt = new char[inputLen];
		int pointer = 0;
		boolean preRepeat = false;
		stackSt[pointer] = input[0];
		for(int i=1; i <= inputLen-1; i++) {
			if (stackSt[pointer] == input[i]) {
				preRepeat = true;
			}else {
				if(preRepeat) 
					--pointer;
				if(stackSt[pointer] != input[i]) {
					stackSt[++pointer] = input[i];
					preRepeat = false;
				}
			}
		}
		System.out.println(" Result is : ");
		
		System.out.println(" Pointer value  is : "+ pointer);
		for(int i=0; i <= pointer; i++) {
				System.out.println(stackSt[i]);
			}
		
	}

}
