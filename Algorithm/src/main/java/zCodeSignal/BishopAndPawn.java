package zCodeSignal;

/*
For bishop = "a1" and pawn = "c3", the output should be
solution(bishop, pawn) = true.

For bishop = "h1" and pawn = "h3", the output should be
solution(bishop, pawn) = false.*/

public class BishopAndPawn {

	public static void main(String[] args) {
		
		String bishop =  "a1";
		String pawn = "c3";
		
		char[] bishopCh = bishop.toCharArray();
	    char[] pawnCh = pawn.toCharArray();
	    int bishopCol = charToInt(bishopCh[0]);
	    int bishopRow = intValue(bishopCh[1]);
	    int pawnCol = charToInt(pawnCh[0]);
	    int pawnRow = intValue(pawnCh[1]);
	    //Diagonal 1 check
	    if((pawnRow+pawnCol) == (bishopRow+bishopCol))
	        System.out.println("Result :"+ true);
	    else if((pawnRow==pawnCol) && (bishopRow==bishopCol) ) 
	    	System.out.println("Result "+ true);
	    else if(Math.abs(pawnRow-bishopRow) == Math.abs(pawnCol-bishopCol))
	    	System.out.println("Result "+ true);
	    else 
	    	System.out.println("Result "+ false);
	}


	static int charToInt(char c){
	    return (int) c % 96;
	}

	static int intValue(char c){
	    return (int) c % 48;
	}

}
