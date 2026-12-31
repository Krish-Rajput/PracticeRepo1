class Solution {
    public boolean check(int[] nums) {
       return helper(nums,0,0);
    }
    private boolean helper(int[] arr,int i,int ct){
        if(ct>=2)return false;
        if(i==arr.length)return true;
        if(arr[i]>arr[(i+1)%arr.length])return helper(arr,i+1,ct+1);
        return helper(arr,i+1,ct);
    }
}