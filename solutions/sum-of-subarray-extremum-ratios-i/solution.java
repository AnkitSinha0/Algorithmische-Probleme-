class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double ans = 0;
        for(int sz = 1 ; sz <= n ; sz++){
            for(int start = 0 ; start <= n - sz ; start++){
                int mx = 0;
                int mn = Integer.MAX_VALUE;
                for(int i = start ; i < start + sz ; i++){
                    if(nums[i]>mx) mx = nums[i];
                    if(nums[i]<mn) mn = nums[i];
                }
                ans += (double) mx/mn;
            }
        }
        return ans;
    }
}