class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        return findNumOfDecodings(s, dp, n);
    }

    int findNumOfDecodings(String s, int[] dp, int n){
        //Reached end successfully
        if(n==0){
            return 1;
        }
        if((n==1 & s.charAt(0)=='0')) {
            return 0;
        }
        if(n==1){
            return 1;
        }

        if(dp[n] == -1){
            int count = 0;
            //Single character
            if(s.charAt(n-1) != '0'){
                count = count + findNumOfDecodings(s, dp, n-1);
            }
            //double character : 10-26
            if(s.charAt(n-2)=='1' 
            || (s.charAt(n-2)=='2' && s.charAt(n-1) >= '0' && s.charAt(n-1) <= '6' )){
                count = count + findNumOfDecodings(s, dp, n-2);
            } 
            dp[n] = count;
        }
        return dp[n];
    }
}
