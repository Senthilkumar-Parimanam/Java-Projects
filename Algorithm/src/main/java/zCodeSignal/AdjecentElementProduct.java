package zCodeSignal;

public class AdjecentElementProduct {

	public static void main(String[] arg) {

		int[] inputArray = {-23, 4, -3, 8, -12};
		int n = inputArray.length;

		int positiveBig = 0;
		int negativeBig = 0;
		int product;
		for (int i = 0; i < n - 1; i++) {
			product = inputArray[i] * inputArray[i + 1];
			if (product > 0) {
				if (positiveBig < product)
						positiveBig = product;
			}else if (product < 0) {
					if (negativeBig == 0)
						negativeBig = product;
					else if (negativeBig < product)
						negativeBig = product;
				}
		}
		if (positiveBig > 0)
			System.out.println("positiveBig :: " + positiveBig);
		else
			System.out.println("negativeBig :: " + negativeBig);

	}

}
