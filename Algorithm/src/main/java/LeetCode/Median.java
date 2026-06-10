package LeetCode;

public class Median {

    public static void main(String[] args){
        /*int[] nums1 = {1,3,5,7};
        int[] nums2 = {2,4,6,8};*/
        /*int[] nums1 = {1,3,5,7};
        int[] nums2 = {2,4,6,8,9};*/
       /* int[] nums1 = {1,2,3,4,5};
        int[] nums2 = {6,7,8,9};*/
        int[] nums1 = {5,6,7,8,9};
        int[] nums2 = {1,2,3,4};
        int sizeOfOne = nums1.length;
        int sizeOfTwo = nums2.length;
        int midValue = (sizeOfOne +  sizeOfTwo)/2;
        int previous= nums1[0];
        int current = nums2[0];
        System.out.println(" midValue : "+ midValue);
        for(int i=1, j=0, k=0; i < midValue+1 && j < sizeOfOne && k < sizeOfTwo; i++){
               while( nums1[j] <= nums2[k] && i <= midValue && j < sizeOfOne && k < sizeOfTwo ){
                   ++j;
                   ++i;
                   previous = current;
                   current = nums1[j];
                   System.out.println(" while 1st array :: previous: "+ i);
                   System.out.println(" while 1st array :: previous: "+ previous);
                   System.out.println(" while 1st array :: current: "+ current);
               }
            while( nums2[k] <= nums1[j] && i <= midValue && j < sizeOfOne && k < sizeOfTwo ){
                ++k;
                ++i;
                previous = current;
                current = nums2[k];
                System.out.println(" while 2nd array ::previous: "+ previous);
                System.out.println(" while 2nd array ::current: "+ current);
            }
        }

        System.out.println(" Final ::previous: "+ previous);
        System.out.println(" Final ::current: "+ current);
        if ( (sizeOfOne +  sizeOfTwo)% 2 == 0){
            System.out.println("  median is Even "+ ((previous+current)/2));
        } else {
            System.out.println("  median is odd "+ current);
        }

    }
}
