 package GoldmanSacs;

/*
You have String array like{'cat','good','tac','act''....} like some 1000 words. 
So if i give input tac ,output should be cat and act.. 
How can we implement with less complexity*/

// 65  - A
// 90 - Z
// 97 - a
//122 - z


public class findAllCombinationSt {

	static String[] strList = {"cat","good","tac","act","aaa","abc"};
	static String searchSt = "cat";
	static int[] searchHash = new int[26];
	static StringBuffer matchList = new StringBuffer(); 
	
	public static void main(String arg[]){
		
		int searchLen = searchSt.length();
		int strListLen = strList.length;
		int hashcode =0;
		int hash=0;
		char[] search = searchSt.toCharArray();
		for(int i=0; i<searchLen;i++){
			hashcode = ((int)search[i]%97)+1;
			hash += hashcode;
			searchHash[hashcode] = 1;
		}
		
		int matchLen=hashcode =0;
		int sthash=0;
		for(int i=0; i<strListLen;i++){
			char[] dummy = strList[i].toCharArray();
			for(int j=0; j<searchLen; j++){
				hashcode = ((int)dummy[j]%97)+1;
				sthash+=hashcode;
				if(searchHash[hashcode] ==1){
					++matchLen;
					
				}else
					break;
				
			}
			if((matchLen == searchLen) && (hash == sthash) )
				matchList.append(strList[i]).append(",");
			matchLen = 0;
			sthash=0;
		}	
			 
	System.out.println(" Match list: "+matchList);
	
	}
			
			
			
		
		
		
		
	
	
	
}
