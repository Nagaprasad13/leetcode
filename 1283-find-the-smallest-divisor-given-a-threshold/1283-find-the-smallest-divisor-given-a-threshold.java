class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int left=1,max=Integer.MIN_VALUE;
        for(int num:nums){
            max=Math.max(num,max);
        }
        int right=max,ans=max;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(threshold_limit(nums,mid,threshold)){
                ans=mid;
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return ans;
    }
    public static boolean threshold_limit(int[] nums,int mid,int threshold){
        int sum=0;
        for(int num:nums){
            sum+=(int)Math.ceil((double)num/mid);//divisor sum
        }
        if(sum<=threshold){
            return true;
        }
        return false;
    }
}