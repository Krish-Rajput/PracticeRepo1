class Solution {
    public void nextPermutation(int[] nums) {
        int anc=-1;
        int n=nums.length;
        for(int i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                anc=i;
                break;
            }
        }
        if(anc==-1){
            Arrays.sort(nums);
            return;
        }
        int si=-1;
        for(int i=n-1;i>anc;i--){
            if(nums[i]>nums[anc]){
                si=i;
                break;
            }
        }
        swap(nums,si,anc);
        Arrays.sort(nums,anc+1,n);
    }
    private void swap(int[] arr,int a,int b){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
}