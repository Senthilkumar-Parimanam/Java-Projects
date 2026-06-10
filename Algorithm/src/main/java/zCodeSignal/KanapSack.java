package zCodeSignal;

public class KanapSack {
	
	public static void main(String[] a) {
		
		int value1= 5;
		int weight1= 3;
		int value2= 7;
		int weight2= 4;
		int maxW= 6 ;
		
	    int value = 0; 

	    if((weight1+ weight2) <= maxW)
	        value = value1+value2;
	    else if(weight1 <= maxW)
	        value = value1;
	     if(weight2 <= maxW){
	             if(value < value2 )
	                 value = value2;
	          }
	           
	    
	    System.out.println("Value == " + value);
	 
	}

}
