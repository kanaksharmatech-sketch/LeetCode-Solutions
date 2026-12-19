/*Problem : Richest Customer Wealth 
  *LeetCode no : 1672
  *Difficulty : Easy
  *Topic : Arrays
  *Run Time : 0ms
  *Time Complexity : O(m*n)
  *Space Complexity : O(1)*/

class Solution {
    public int maximumWealth(int[][] accounts) {
        
        int maxwealth=0;
        for(int i=0;i<accounts.length;i++){
            int currwealth=0;
            for(int j=0;j<accounts[i].length;j++){
                currwealth += accounts[i][j];
            }
        
            if(currwealth > maxwealth){
                maxwealth=currwealth;
            }
        }
        return maxwealth;
        }
    }
