package zCodeSignal;



/*For sequence = [1, 3, 2, 1], the output should be
solution(sequence) = false.

There is no one element in this array that can be removed in order to get a strictly increasing sequence.

For sequence = [1, 3, 2], the output should be
solution(sequence) = true.

You can remove 3 from the array to get the strictly increasing sequence [1, 2]. Alternately, you can remove 2 to get the strictly increasing sequence [1, 3].
*/



public class AlmostIncresingArray {

	public static void main(String[] args) {
		
		int[] sequence = {1, 3, 2, 1};
		int n = sequence.length;
		int count = 0;
		boolean result = false;
		if (n > 1) {
			for (int i = 0, element = sequence[0]; i <= n - 2; i++) {
				if (element >= sequence[i + 1]) {
					++count;
				} else {
					element = sequence[i + 1];
				}

			}
			if (count > 1)
				result = false;
			else
				result = true;
		}
		System.out.println("Result :: "+ result);

	}

}
