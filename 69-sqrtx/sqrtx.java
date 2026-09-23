class Solution {
    public int mySqrt(int x) {
         int ans =0;
        switch(x){
            case 0: return 0;
            case 1: return 1;
            case 2: return 1;
        }
        int left = 1;
        int right = x/2;
       
        while(left<=right){
            int mid = left + (right -left)/2;
            if(mid<= x/mid){
                ans = mid;
                left = mid+1;
            }
            else{
                right = mid-1;
            }
        }
        
        return ans;
    }
         
}    