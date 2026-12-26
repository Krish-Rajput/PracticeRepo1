class Solution {
    public int countPrimes(int n) {
        if (n <= 2) {
            return 0;
        }
        boolean[] arr=new boolean[n];
        for(int i=0;i<n;i++){
            arr[i]=true;
        }
        for(int i=2;i*i<n;i++){
            if(!arr[i])continue;
            for(int j=i*i;j<n;j+=i){
                if(arr[j]==true)arr[j]=false;
            }
        }
        int ct=0;
        for(int i=2;i<n;i++){
            if(arr[i]==true)ct++;
        }return ct;
    }
}