class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int [] prefix = new int [n];
        int [] suffix = new int [n];
        int l = 0;
        int r=n-1;
        int a =0;
       
        prefix[0]=height[0];
        for(int i=1;i<n;i++){
            prefix[i]=Math.max(prefix[i-1],height[i]);
        }
        suffix[n-1]=height[n-1];
        for(int i=n-2;i>=0;i--){
            suffix[i]=Math.max(suffix[i+1],height[i]);
        }
        for(int i=0;i<n;i++){
            a+=Math.min(prefix[i],suffix[i])-height[i];
        }
    return a;
    }

}
