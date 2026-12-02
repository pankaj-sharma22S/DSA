class Solution {
   
    public int minFallingPathSum(int[][] matrix) {
       int n=matrix.length;
        int[][]dp=new int[n][n];
       
        for(int i=0; i<n; i++){
           dp[n-1][i]=matrix[n-1][i];
        }
        for(int i=n-2; i>=0; i--){
            for(int j=0; j<n; j++){
                int mini=Integer.MAX_VALUE;
                int down=dp[i+1][j];
                int left=Integer.MAX_VALUE;
                int right=Integer.MAX_VALUE;
                if(j>0){
                left=dp[i+1][j-1];
                }
                if(j<n-1){
                right=dp[i+1][j+1];
                }
                mini=Math.min(down,Math.min(left,right));
                dp[i][j]=matrix[i][j]+mini;

            }
           
        }
       int mini=Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            mini=Math.min(mini,dp[0][i]);
        }
        return mini;
    }
}