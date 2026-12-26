class Solution {
    public boolean isPalindrome(String s) {
        String x = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        int n = x.length();
        int l = 0;
        int r = n-1;
        while(l<=r){
            if(x.charAt(l)!=x.charAt(r)){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}
