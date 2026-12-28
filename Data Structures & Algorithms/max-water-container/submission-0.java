class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int l = 0;
        int r = n-1;
        int m = 0;

        while(l<r){
            int w = r-l;
            int minh= Math.min(heights[l],heights[r]);;
            m = Math.max(m,w*minh);

            if(heights[l]<heights[r]){
                l++;
            }else{
                r--;
            }
        }
        return m;
    }
}
