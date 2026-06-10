package MoneyGram;

public class ValueList {

	private String country;
	private String state;
	private String idType;
	private String idFormat;

	public ValueList(String count, String stat, String type, String format) {
		country = count;
		state = stat;
		idType = type;
		idFormat = format;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getIdType() {
		return idType;
	}

	public void setIdType(String idType) {
		this.idType = idType;
	}

	public String getIdFormat() {
		return idFormat;
	}

	public void setIdFormat(String idFormat) {
		this.idFormat = idFormat;
	}

}
