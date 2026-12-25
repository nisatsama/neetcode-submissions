class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>>map=new HashMap<>();
        for(String s : strs){
            int [] f = new int [26];
            for(int i=0;i<s.length();i++){
                f[s.charAt(i)-'a']++;
            }    
            StringBuilder sb = new StringBuilder();
            for(int c : f){
                sb.append('#').append(c);
            }
            String key = sb.toString();
            map.computeIfAbsent(key,k->new ArrayList<>()).add(s);

        }
        return new ArrayList<>(map.values());
    }
}
