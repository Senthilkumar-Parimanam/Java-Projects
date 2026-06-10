package Creational;

public class SingletonGS {

	private String msg ;
	private static int count = 0;
	private static SingletonGS oddInstance = null; 
	private static SingletonGS evenInstance = null;
	
	private SingletonGS(String msg) {
		this.msg = msg;
	}

	public String getMsg() {
		return msg;
	}

	public static SingletonGS getInstance() {
		++count;
		System.out.println(" Private Constructor :: Object no is :: " + count + " :: " + count % 2);
		if (count % 2 > 0)
			return getOddInstance();
		else
			return getEvenInstance();

	}

	private static SingletonGS getOddInstance() {
		if(oddInstance == null){
			oddInstance =  new SingletonGS(" Singleton Object :: Odd");
		}
		return oddInstance;
	}

	private static SingletonGS getEvenInstance() {
		if(evenInstance == null){
			evenInstance =  new SingletonGS(" Singleton Object :: Even ");
		}
		return evenInstance;
	}

	public static void main(String[] args) {
	 System.out.println(" Goldman Sachs ::  "+ getInstance().getMsg());
	 System.out.println(" Goldman Sachs ::  "+ getInstance().getMsg());
	 System.out.println(" Goldman Sachs ::  "+ getInstance().getMsg());
	 System.out.println(" Goldman Sachs ::  "+ getInstance().getMsg());

	}

}
