class Solution {
    public void setZeroes(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        HashMap<Integer,Boolean> zr=new HashMap<>();
        HashMap<Integer,Boolean> zc=new HashMap<>();
        for(int r=0;r<m;r++){
            for(int c=0;c<n;c++){
                if(matrix[r][c]==0){
                    zr.put(r,true);
                    zc.put(c,true);
                 }
             }
        }for(int r=0;r<m;r++){
            for(int c=0;c<n;c++){
                if(zr.containsKey(r) || zc.containsKey(c)){
                    matrix[r][c]=0;
                }
            }
        }
    }
}