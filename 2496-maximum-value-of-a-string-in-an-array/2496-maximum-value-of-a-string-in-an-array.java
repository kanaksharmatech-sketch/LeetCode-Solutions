class Solution {
    public int maximumValue(String[] strs) {
        int max= 0;
        for(String s : strs){
            max = Math.max(max , value(s));
        }
        return max;
    }

    private int value(String s){
        int num =0;
        
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(!Character.isDigit(c)){
                return s.length();
            }
            num = num *10 + (c - '0');
        }
        return num;
    }
}