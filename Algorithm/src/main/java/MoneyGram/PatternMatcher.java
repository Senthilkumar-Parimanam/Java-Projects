package MoneyGram;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;


public class PatternMatcher {

	
	private List<ValueList> inputList = new ArrayList();
	private Map<PatternString, List<String>> hashMapPattern = new HashMap();
	
	
	public void getValues(){
		System.out.println("getValues ");
		inputList.add(new ValueList("US","Florida","Flordia Driving License ","-000A"));
		inputList.add(new ValueList("US","Newyork","Newyork Driving License ","00-A0"));
		inputList.add(new ValueList("US","Texas","Texax Driving License ","A-000"));
		inputList.add(new ValueList("US","Atlanta","Atlanta Driving License ","0A0-0"));
		inputList.add(new ValueList("US","Los Angel","LA Driving License ","0A00-"));
		inputList.add(new ValueList("US","Miami","Miami Driving License ","B-123"));
	}
	
	
	public void setHashMapPattern(){
		System.out.println("setHashMapPattern ");
		int len = inputList.size();
		List<String> mapValueList= null;
		for(int i=0; i<len; i++){
			PatternString obPattern =new PatternString(inputList.get(i).getIdFormat());
			System.out.println(obPattern.getSearchFormat());
			if(hashMapPattern.containsKey(obPattern)){
				mapValueList = hashMapPattern.get(obPattern);
				mapValueList.add(inputList.get(i).getIdType());
			}else{
				mapValueList = new ArrayList<String>();
				mapValueList.add(inputList.get(i).getIdType());
				hashMapPattern.put(obPattern, mapValueList);
			}
		}
	}
			
	public List<String> searchPattern(PatternString patternSt){
		System.out.println(" searchPattern : "+ patternSt.getSearchFormat() );
		List<String> res= null;
		if(patternSt != null)
			res = hashMapPattern.get(patternSt);
		else
			System.out.println("Pattern is Null");
			
		return res;
	}
		
	
	public static void main(String arg[]){
		PatternMatcher obj = new PatternMatcher();
		obj.getValues();
		obj.setHashMapPattern();
		PatternString searchPat = new PatternString("89-Z1");
		List<String> resultList = obj.searchPattern(searchPat);
		if(resultList!= null){
			Iterator listIt = resultList.iterator();
			System.out.println("List of matched pattern for the searched pattern: " );
			while(listIt.hasNext()){
				System.out.println((String)listIt.next() );
			}
		}else{
			System.out.println("Pattern is not found" );
		}
			
	}

}



