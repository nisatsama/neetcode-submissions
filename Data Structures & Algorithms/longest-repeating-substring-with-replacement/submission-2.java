class Solution {
    public int characterReplacement(String s, int k) {
        int [] f = new int [26];
        int l =0;
        int mf = 0;
        int ml=0;
        for(int i=0;i<s.length();i++){
            char c =s.charAt(i);
            f[c-'A']++;
            mf = Math.max(mf,f[c-'A']);
            while((i-l+1)-mf>k){
                f[s.charAt(l)-'A']--;
                l++;
            }
            ml=Math.max(ml,i-l+1);
        }
        return ml;
    }
}