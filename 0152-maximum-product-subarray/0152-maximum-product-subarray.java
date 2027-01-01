class Solution {
    public int maxProduct(int[] nums) {
        int res=nums[0];
        int currmax=nums[0];
        int currmin=nums[0];
        int n=nums.length;
        for(int i=1;i<n;i++){
            int a=nums[i];
            int temp=Math.max(a,Math.max(currmax*a,currmin*a));
            currmin=Math.min(a,Math.min(currmax*a,currmin*a));
            currmax=temp;
            res=Math.max(res,currmax);
        }
        return res;
    }
}