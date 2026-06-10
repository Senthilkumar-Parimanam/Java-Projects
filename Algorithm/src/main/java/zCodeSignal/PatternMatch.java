package zCodeSignal;


/*pattern: "00"
s: "aaaaaaaaaa"
	
	pattern: "11"
		s: "bbbbbbbbbb"*/

public class PatternMatch {

	public static void main(String[] arg) {

		int result = checkMatch();
		System.out.println(" Result :: " + result);

	}

	static int checkMatch() {
		String pattern =  "010";
		String s = "amazing" ;
		char[] patternCh = pattern.toCharArray();
		char[] stringCh = s.toCharArray();
		int patternSize = pattern.length();
		int sSize = s.length();
		int result = 0;
		if ( patternSize > sSize) {
			return result;
		}
		for (int i = 0; i <= patternSize - 1; i++) {
			if (!(patternCh[i] == 48 || patternCh[i] == 49)) {
				return result;
			}
		}
		int[] convertedSt = new int[sSize];
		for (int i = 0; i <= sSize - 1; i++) {
			if (stringCh[i] == 'a' || stringCh[i] == 'e' || stringCh[i] == 'i' || stringCh[i] == 'o'
					|| stringCh[i] == 'u')
				convertedSt[i] = '0';
			else
				convertedSt[i] = '1';
		}
		for (int i = 0; i < sSize - patternSize ; i++) {
			int count = 0;
			for (int k=0,j=i-1; k <= patternSize-1  ;j++,k++) {
				if (patternCh[k] == convertedSt[j])
					++count;
				else
					break;
				 
			}
			if (count == patternSize)
				++result;
		}
		return result;



	}

}
