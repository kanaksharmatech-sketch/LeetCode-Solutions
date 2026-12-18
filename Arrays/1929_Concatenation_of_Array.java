/*Problem : Concatenation of Aray
  *LeetCode no : 1929
  *Difficulty : Easy
  *Topic : Arrays
  *Run Time : 0ms
  *Time Complexity : O(n)
  *Space Complexity : O(n)*/

class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] ans = new int[2*n];
        for(int i=0;i<nums.length;i++){
            ans[i]=nums[i];
            ans[i+n]=nums[i];
        }
        return ans;
           }
}
