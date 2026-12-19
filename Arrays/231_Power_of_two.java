/*Problem : Power of two 
  *LeetCode no : 231
  *Difficulty : Easy
  *Topic : bit Manipulation
  *Run Time : 0ms
  *Time Complexity : O(1)
  *Space Complexity : O(1)*/

class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n>0 && (n&n-1)==0){
            return true;
        }
        else{
            return false;
        }
}   }
