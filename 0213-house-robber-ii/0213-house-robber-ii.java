// Bottom up approach
class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1){
            return nums[0];
        }
        if(n == 2){
            return Math.max(nums[0], nums[1]);
        }
        int[] dp = new int[n+1];

        //case 1 :- take first house, hence skip the last house
        dp[0] = 0;
        for(int i=1; i<=n-1; i++){
            int skip = dp[i-1];
            int take = nums[i-1] + ((i-2 >= 0) ? dp[i-2] : 0);
            dp[i] = Math.max(skip, take);
        }
        int result1 = dp[n-1];
        Arrays.fill(dp, 0);

        //case 2 :- Take second house, hence take the last house
        dp[0] = 0;
        dp[1] = 0;
        for(int i=2; i<=n; i++){
            int skip = dp[i-1];
            int take = nums[i-1] + ((i-2 >= 0) ? dp[i-2] : 0);
            dp[i] = Math.max(skip, take);
        }
        int result2 = dp[n];
        
        return Math.max(result1, result2);
    }
}