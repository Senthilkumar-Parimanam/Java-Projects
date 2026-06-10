package MoneyGram;

public class PatternString {

	private String searchFormat;
	private int hashValue = 0;

	public PatternString(String st) {
		searchFormat = st;
	}

	public String getSearchFormat() {
		return searchFormat;
	}

	public void setSearchFormat(String inputSt) {
		this.searchFormat = inputSt;
	}

	public int hashCode() {
		// ASCII Value= 0 : 48 to 9 : 57
		// ASCII Value= A : 65 to z : 90
		// ASCII Value= - : 45

		int alphbetValue = 13;
		int numberValue = 19;
		int spcialChValue = 29;
		if (hashValue == 0) {
			int len = searchFormat.length();
			char[] ch = searchFormat.toCharArray();
			for (int i = 0; i < len; i++) {
				if ((ch[i] >= 48) && (ch[i] <= 57)) {
					hashValue += (i * i) * Math.pow(numberValue, i);
				} else if ((ch[i] >= 65) && (ch[i] <= 90)) {
					hashValue += (i * i) * Math.pow(alphbetValue, i);
				} else if (ch[i] == 45) {
					hashValue += (i * i) * Math.pow(spcialChValue, i);
				}
			}
		}
		System.out.println(searchFormat + " hash Value is" + hashValue);
		return hashValue;
	}

	public boolean equals(Object ob) {

		PatternString st = (PatternString) ob;
		if (this.hashCode() == st.hashCode())
			return true;
		else
			return false;
	}

}
