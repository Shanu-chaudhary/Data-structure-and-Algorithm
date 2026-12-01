class Solution {
    //Constant space
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1){
            return nums[0];
        }
        if(n == 2){
            return Math.max(nums[0], nums[1]);
        }
        
        int pp = 0;
        int p = nums[0];
        for(int i=2; i<=n; i++){
            int take = nums[i-1] + pp;
            int skip = p;
            int temp = Math.max(take, skip);
            pp = p;
            p = temp;
            
        }
        return p;
        
    }
}