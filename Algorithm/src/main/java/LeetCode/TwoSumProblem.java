package LeetCode;

import java.util.*;


/*
* Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.

You may assume that each input would have exactly one solution, and you may not use the same element twice.

You can return the answer in any order.



Example 1:

Input: nums = [2,7,11,15], target = 9
Output: [0,1]
Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].

Example 2:

Input: nums = [3,2,4], target = 6
Output: [1,2]

Example 3:

Input: nums = [3,3], target = 6
Output: [0,1]

*
* */

public class TwoSumProblem {

    public static void main(String[] arg){
        TwoSumProblem object = new TwoSumProblem();
        int[] nums = {3,3};
        int target = 7;
        object.twoSum(nums,target);
    }

    class Pair {
        int x;
        int y;

        public Pair(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int hashCode() {
            return x * y;
        }

        public boolean equals(Object object) {
            Pair ob = (Pair) object;
            boolean result = false;

            if ((x == ob.x && y == ob.y) ||
                    (x == ob.y && y == ob.x)) {
                result = true;
            }
            return result;
        }
    }

        public int[] twoSum(int[] nums, int target) {
            int n = nums.length;
            HashSet<Pair> pairSet = new HashSet();
            Map<Integer, Integer> valueMap = new HashMap();
            for (int i = 0; i < n; i++) {
                valueMap.put(Integer.valueOf(target - nums[i]), Integer.valueOf(i));
            }
            int value =0;
            for (int i = 0; i < n; i++) {
                if (valueMap.containsKey(nums[i])) {
                    value = valueMap.get(nums[i]).intValue();
                    if(value != i){
                        Pair pair = new Pair(value, i);
                        pairSet.add(pair);
                    }
                }
            }
            List<Integer> pairList =  new ArrayList();
            pairSet.stream().forEach( pair -> {
                System.out.println("x:: "+pair.x+" y:: "+pair.y);
                pairList.add(pair.x);
                pairList.add(pair.y);
            });
            int[] pairArray = pairList.stream().mapToInt(Integer::intValue).toArray();
            return pairArray;
        }


    }
