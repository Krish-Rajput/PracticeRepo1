class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n1=0;
        int n2=0;
        int ct1=0;
        int ct2=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(ct1>0&&nums[i]==n1)ct1++;
            else if(ct2>0&&nums[i]==n2)ct2++;
            else if(ct1==0){
                n1=nums[i];
                ct1=1;
            }
            else if(ct2==0){
                n2=nums[i];
                ct2=1;
            }else{
                ct1--;
                ct2--;
            }}
            int v1=0;
            int v2=0;
            for(int i=0;i<n;i++){
                if(ct1>0&&nums[i]==n1)v1++;
                else if(ct2>0&&nums[i]==n2)v2++;
            }
            List<Integer> res=new ArrayList<>();
            int maxi=n/3;
            if(ct1>0&&v1>maxi)res.add(n1);
            if(ct2>0&&v2>maxi)res.add(n2);
            return res;
        
    }
}