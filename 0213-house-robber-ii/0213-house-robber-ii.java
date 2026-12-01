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
        int p = 0;
        int pp = 0;
        for(int i=1; i<=n-1; i++){
            int skip = p;
            int take = nums[i-1] + pp;
            int temp = Math.max(skip, take);
            pp = p;
            p = temp;
        }
        int result1 = p;
        // Arrays.fill(dp, 0);

        //case 2 :- Take second house, hence take the last house
        p = 0;
        pp = 0;
        for(int i=2; i<=n; i++){
            int skip = p;
            int take = nums[i-1] + pp;
            int temp = Math.max(skip, take);
            pp = p;
            p = temp;
        }
        int result2 = p;
        
        return Math.max(result1, result2);
    }
}