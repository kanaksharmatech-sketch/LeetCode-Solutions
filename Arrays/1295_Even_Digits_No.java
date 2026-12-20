/*Problem : Even digits no 
  *LeetCode no : 1295
  *Difficulty : Easy
  *Topic : Arrays
  *Run Time : 2ms
  *Time Complexity : O(n)
  *Space Complexity : O(1)*/
class Solution {
    public int findNumbers(int[] nums) {
        int count=0;
        
        for(int i=0;i<nums.length;i++){
            int digit=0;
            while(nums[i]!=0){
                nums[i]=nums[i]/10;
                digit++;
            }
            if(digit%2==0){
                count++;
            }
        }
        return count;
    }
}
