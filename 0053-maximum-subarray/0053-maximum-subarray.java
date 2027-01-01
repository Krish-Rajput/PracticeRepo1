class Solution {
    public int maxSubArray(int[] nums) {
        int maxsum=Integer.MIN_VALUE;
        int currsum=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            int a=nums[i];
            currsum=Math.max(a,currsum+a);
            maxsum=Math.max(currsum,maxsum);
        }
        return maxsum;
    }
}