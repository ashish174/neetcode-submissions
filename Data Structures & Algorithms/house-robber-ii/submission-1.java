class Solution {
    //dp[i] = dp[i-1]  exclude i
    //      = nums[i-1] + dp[i-2]    include i        
    public int rob(int[] nums) {
        int n = nums.length;
        if (n==0) return 0;
        if (n == 1) return nums[0];
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        int skipLast = findMaxLoot(0, nums.length-1, nums, dp);
        Arrays.fill(dp, -1);
        int skipFirst = findMaxLoot(1, nums.length-1, nums, dp);
        return Integer.max(skipLast, skipFirst);
    }

    int findMaxLoot(int st_index, int size, int[] nums, int[] dp){
        if(size==0) return 0;
        if (size==1) return nums[st_index];
        int lastIndex = st_index + size - 1;
        

        if(dp[lastIndex]==-1){
            int skipLast = findMaxLoot(st_index, size - 1, nums, dp);
            int robLast = nums[lastIndex]
                + findMaxLoot(st_index, size - 2, nums, dp);
            dp[lastIndex] = Integer.max(skipLast, robLast);
        }
        return dp[lastIndex];
        
        



    }
}
