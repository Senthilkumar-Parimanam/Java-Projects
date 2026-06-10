package LeetCode;

public class RemoveDuplicatesFromArray {

    public static void main(String[] args) {

        int[] nums = {0,0,1,1,1,2,2,3,3,4};
        int length = nums.length;
        int pointer=0, runner=1;
        for(; runner < length;){
            if(nums[pointer] != nums[runner]){
                nums[++pointer] = nums[runner];
            }
            ++runner;
        }
        System.out.println( " Length of Array without dupliates : "+pointer);
        for(int i=0; i < pointer; i++){
            System.out.println ( " Array Value : "+ nums[i]);
        }

    }
}
