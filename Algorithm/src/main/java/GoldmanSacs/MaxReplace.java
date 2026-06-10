package GoldmanSacs;

public class MaxReplace {
	
	public static void main(String arg[] ){
		char[] st = {'a', 'b','b', 'a','a','b', 'b', 'a', 'b', 'b' };
		char searchSt = 'b';
		int total = st.length;
		int start=0,end=0,matchLen=0,unmatchLen=0;
		for(int i=0;i<total;i++){
			if(searchSt == st[i]){
				++matchLen;
				if(start == 0)
						start = i ;
				else
					  end = i;
			}else{
				if(start !=0){
					++unmatchLen;
					if(unmatchLen >= matchLen)
						start=end=matchLen=unmatchLen=0;
				}
			}
		}
		System.out.println("Start Index = "+ start);
		System.out.println("End Index = "+end);
	
	}
}
		
		
		
