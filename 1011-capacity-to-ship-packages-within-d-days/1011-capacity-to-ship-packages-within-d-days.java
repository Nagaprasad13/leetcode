class Solution {
    public int shipWithinDays(int[] nums, int days) {
        int left=Integer.MIN_VALUE;
        int right=0;
        for(int num:nums){
            left=Math.max(left,num);
            right+=num;
        }
        int ans=right;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(cargo_limit(nums,mid,days)){
                ans=mid;
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return ans;
    }
    public static boolean cargo_limit(int[] nums,int weight_limit,int days_limit){
        int tot_cargo=0;
        int days_taken=1;
        for(int num:nums){
            if(tot_cargo+num<=weight_limit){
                tot_cargo+=num;
            }
            else{
                days_taken++;
                tot_cargo=num;
            }
        }
        return days_taken<=days_limit;
    }
}