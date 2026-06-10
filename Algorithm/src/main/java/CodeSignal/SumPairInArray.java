package CodeSignal;

import java.util.HashSet;
import java.util.Set;

public class SumPairInArray {

	public static void main(String[] arg) {

		int[] a = { 2, 4, 7, 5, 3, 5, 8, 5, 1, 7 };
		int m = 4, k = 10;
		int n = a.length;
		int count = 0;
		
		System.out.println("Sub Array Length  :: "+ m);
		System.out.println("Sum Value  :: "+ k);
		for (int i = 0; (i + m - 1) < n - 1; i++) {
			count += checkSum(i, i + m - 1, a, k);
		}

		System.out.println("Count :: "+ count);

	}

	static int checkSum(int start, int end, int[] a, int sum) {

		Set<Integer> subtractionSet = new HashSet<>();
		for (int i = start; i <= end; i++) {
			subtractionSet.add(Integer.valueOf(sum - a[i]));
		}
		int count = 0;
		for (int i = start; i <= end; i++) {
			if (subtractionSet.contains(Integer.valueOf(a[i])))
				++count;
		}
		if (count > 0)
			count /= 2;
		System.out.println("Sub Array :: ");
		for (int i = start; i <= end; i++) {
			System.out.print(a[i]+",");
		}
		System.out.println("Pair :: "+ count);
		return count;

	}

}
