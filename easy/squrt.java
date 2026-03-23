package easy;
class squrt {
    public int mySqrt(int x) {
        int n=x;
        if (n<2){
            return n;
        }
        int start=0,end=n,mid,ans=0;
        while(start<=end){
            mid=start+(end-start)/2;
            if(mid==n/mid){
                ans=mid;
                break;
            }
            else if(mid<=n/mid){
                ans=mid;
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return ans;
    }
}