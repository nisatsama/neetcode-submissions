class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int l = 0;
        int m =0;
        HashSet<Character>set= new HashSet<>();
        for(int r = l;r<n;r++){
            char c = s.charAt(r);
            while(set.contains(c)){
                
                set.remove(s.charAt(l));
                l++;
            }
            set.add(c);
            m = Math.max(m,r-l+1);
        }
        return m;
    }
}
