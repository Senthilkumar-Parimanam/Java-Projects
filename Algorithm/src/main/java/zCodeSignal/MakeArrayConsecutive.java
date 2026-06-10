package zCodeSignal;


/*For statues = [6, 2, 3, 8], the output should be
solution(statues) = 3.

Ratiorg needs statues of sizes 4, 5 and 7.*/


public class MakeArrayConsecutive {

	public static void main(String[] args) {
		int[] statues = { 6, 2, 3, 8 };
		int n = statues.length;
		int result = 0;
		boolean start = false;
		if (n > 0) {
			int bigNo = statues[0];
			for (int i = 1; i <= n - 1; i++) {
				if (bigNo < statues[i])
					bigNo = statues[i];
			}
			int[] hashTable = new int[bigNo + 1];
			for (int i = 0; i <= n - 1; i++) {
				hashTable[statues[i]] = 1;
			}
			for (int i = 0; i <= bigNo; i++) {
				if (hashTable[i] == 0 && start)
					++result;
				if (hashTable[i] == 1)
					start = true;
			}
		}

		System.out.println(" result :: " + result);
	}

}
