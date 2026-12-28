class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int srow=0;
        int scol=0;
        int erow=m-1;
        int ecol=n-1;
        List<Integer> res=new ArrayList<>();

        while(srow<=erow && scol<=ecol){
            //top
            for(int j=scol;j<=ecol;j++){
                res.add(matrix[srow][j]);
            }
            //right
            for(int j=srow+1;j<=erow;j++){
                res.add(matrix[j][ecol]);
            }
            //bottom
            for(int j=ecol-1;j>=scol;j--){
                if(srow==erow){
                    break;
                }
                res.add(matrix[erow][j]);
            }
            //left
            for(int j=erow-1;j>=srow+1;j--){
                if(scol==ecol){
                    break;
                }
                res.add(matrix[j][scol]);
            }
            srow++;erow--;ecol--;scol++;
        }
        return res;

    }
}