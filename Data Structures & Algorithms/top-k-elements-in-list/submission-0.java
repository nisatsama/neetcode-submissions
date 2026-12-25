class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>map= new HashMap<>();
        for(int i : nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        List<Integer> buckets [] = new List[nums.length+1];
        for(int i : map.keySet()){
            int j = map.get(i);
            if(buckets[j]==null){
                buckets [j]=new ArrayList<>();
            }
            buckets[j].add(i);
        }
        int idx = 0;
        int [] res = new int [k];
        for(int i=buckets.length-1;i>=0&&idx<k;i--){
            if(buckets[i]!=null){
                for(int j : buckets[i]){
                    res[idx++]=j;
                    if(idx==k)break;
                }
            }
        }
        return res;
    }
}
