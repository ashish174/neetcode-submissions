class Solution {
    public int countSubstrings(String s) {
        int palindromesCount = 0;
        //odd length
        for(int i=0; i < s.length(); i++){
            int left = i, right = i;
            while(left >=0 && right < s.length() && s.charAt(left)==s.charAt(right)){
                //found odd length palindrome
                palindromesCount++;
                left--;
                right++;
            }
        }

        //even length
        for(int i=0; i<s.length();i++ ){
            int left = i, right = i+1;
            while(left>=0 && right < s.length() && s.charAt(left)==s.charAt(right)){
                //found even length palindrome
                palindromesCount++;
                left--;
                right++;
            }
        }
        return palindromesCount;
        
    }
}
