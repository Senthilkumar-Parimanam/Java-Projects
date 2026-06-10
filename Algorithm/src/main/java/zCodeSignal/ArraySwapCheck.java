package zCodeSignal;




/*For a = [1, 3, 5, 6, 4, 2], the output should be solution(a) = true.

The new array b will look like [1, 2, 3, 4, 5, 6], which is in strictly ascending order, so the answer is true.

For a = [1, 4, 5, 6, 3], the output should be solution(a) = false.

The new array b will look like [1, 3, 4, 6, 5], which is not in strictly ascending order, so the answer is false.
*/



public class ArraySwapCheck {

	public static void main(String[] arg) {
		int[] a = {1, 3, 5, 6, 4, 2};
		int n = a.length - 1;
		boolean result = false;
		int[] b = new int[n];
		int j = 0;
		b[0] = a[0];
		int prev = b[0];
		for (int i = 1; i <= n - 1; i++) {
			if (i % 2 != 0) {
				b[i] = a[n - i];
			} else {
				b[i] = a[++j];
			}
			if (prev < b[i]) {
				prev = b[i];
				result = true;
			} else {
				result = false;
				break;
			}

		}
		System.out.println(" result::: "+ result);
		
	}

}
