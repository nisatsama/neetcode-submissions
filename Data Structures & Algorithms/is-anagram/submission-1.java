class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Integer>f1= new HashMap<>();
        HashMap<Character,Integer>f2= new HashMap<>();
        for(char c : s.toCharArray()){
            f1.put(c,f1.getOrDefault(c,0)+1);
        }
        for(char c : t.toCharArray()){
            f2.put(c,f2.getOrDefault(c,0)+1);
        }
        for(char c : s.toCharArray()){
            if(!f1.get(c).equals(f2.get(c))){
                return false;
            }
        }
        return true;
    }
}
