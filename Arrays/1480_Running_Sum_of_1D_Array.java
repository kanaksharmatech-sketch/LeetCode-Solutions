/*Problem : Running Sum of 1D Array 
  *LeetCode no : 1480
  *Difficulty : Easy
  *Topic : Arrays
  *Run Time : 0ms
  *Time Complexity : O(n)
  *Space Complexity : O(n)*/

class Solution {
    public int[] runningSum(int[] nums) {
        int[] result = new int[nums.length];
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            result[i]=sum;
        }
        return result;
    }
}
