package zCodeSignal;


/*For n = 2, the output should be
solution(n) = 5;
For n = 3, the output should be
solution(n) = 13.
*/


public class ShapeArea {

	public static void main(String[] args) {
		int result = 0;
		int n = 5;
		if (n == 0)
			result = 0;
		else {
			int lastNo = 1 + (n - 1) * 2;
			int nOdd = (lastNo % 2 == 0) ? (lastNo / 2) : (lastNo / 2) + 1;
			result = (nOdd * nOdd) + (nOdd - 1) * (nOdd - 1);
		}
		System.out.println(" Result :: " + result);
	}

}
