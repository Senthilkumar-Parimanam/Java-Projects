package CodeSignal;

public class ArraySum {

	public static void main(String st[]) {

		int[] a = {4, 0, 1, -2, 3};
		int n = a.length;
		System.out.println("n : "+ n);
		int[] b = new int[n];
		System.out.println(" n : " + n);
		if (n >= 1) {
			for (int i = 0; i < n; i++) {
				b[i] = get(i - 1, a) + a[i] + get(i + 1, a);
			}
		}
		for (int i = 0; i < n; i++) {
			System.out.println(b[i]);
		}
	}

	public static int get(int loc, int[] a) {

		int n = a.length;

		if (loc <= 0 || loc >= n)
			return 0;
		else
			return a[loc];

	}

}
