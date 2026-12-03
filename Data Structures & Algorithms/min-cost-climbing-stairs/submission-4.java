class Solution {
    //m(n) = Min{m(n-1) + cost[n-1] , m(n-2) + cost[n-2]}
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] memoization = new int[n+1];
        memoization[n] = findMinCost(n, cost, memoization);
        return memoization[n];
    }

    int findMinCost(int n, int[] cost, int[] memoization){
        if(n<=1){
            return 0;
        }
        if(n==2){
            return Math.min(cost[0], cost[1]);
        }
        if(memoization[n]==0){
            memoization[n] = Math.min((findMinCost(n-1, cost, memoization)+ cost[n-1]) , (findMinCost(n-2, cost, memoization)+ cost[n-2]));
        }
        return memoization[n];
    }

}
