class Solution {
    int helper(int[]nums,int st,int end){
        if(st==end){
            return nums[st];
        }
        if(st+1==end){
            return Math.max(nums[st],nums[end]);
        }
        int prev=nums[st];
        int prev2=0;

        for(int i=st+1; i<=end; i++){
            int pick=nums[i]+prev2;
            int not_pick=prev;

            int curr=Math.max(pick,not_pick);
              prev2 = prev;
            prev = curr;

        }
        return prev;
    }
    public int rob(int[] nums) {
        int n=nums.length;
          if (n == 1) {
            return nums[0];
        }
        int case1=helper(nums,1,n-1);
        int case2=helper(nums,0,n-2);
        int maxi=Math.max(case1,case2);
        return maxi;
    }
}