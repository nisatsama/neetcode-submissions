class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s : strs){
            sb.append(s.length()).append("#").append(s);
        }
        String encoded_string = sb.toString();
return encoded_string;
    }

    public List<String> decode(String str) {
        List<String>decoded_strs=new ArrayList<>();
       int i = 0;

        while (i < str.length()) {
            
            int j = str.indexOf('#', i);
            
            
            int len = Integer.parseInt(str.substring(i, j));
            
           
            int start = j + 1;
            int end = start + len;
            decoded_strs.add(str.substring(start, end));
            
            
            i = end;
        }
return decoded_strs;
    }
}
