package zCodeSignal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*For inputArray = ["aba", "aa", "ad", "vcd", "aba"], the output should be
solution(inputArray) = ["aba", "vcd", "aba"].*/

public class AllLongestStr {

	public static void main(String arg[]) {
		String[] inputArray = { "aba", "aa", "ad", "vcd", "aba" };

		Map<Integer, List<String>> resultMap = new HashMap<>();
		int size = inputArray.length;
		int bigLen = 0;
		int len = 0;
		List<String> str = null;
		for (int i = 0; i <= size - 1; i++) {
			len = inputArray[i].length();
			if (resultMap.containsKey(Integer.valueOf(len))) {
				str = resultMap.get(len);
				str.add(inputArray[i]);
			} else {
				str = new ArrayList<>();
				str.add(inputArray[i]);
				resultMap.put(len, str);
			}
			if (bigLen < len)
				bigLen = len;
		}
		String[] strArray = resultMap.get(bigLen).toArray(new String[0]);

	}

}
