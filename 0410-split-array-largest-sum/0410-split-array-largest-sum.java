class Solution {
    public int splitArray(int[] nums, int k) {
        int left=Integer.MIN_VALUE,right=0;
        for(int num:nums){
            left=Math.max(left,num);
            right+=num;
        }
        int ans=right;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(sum_limit(nums,mid,k)){
                ans=mid;
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return ans;
    }
    public static boolean sum_limit(int[] nums,int limit,int k){
        int array_split=1;
        int tot_sum=0;
        for(int num:nums){
            if(tot_sum+num<=limit){
                tot_sum+=num;
            }
            else{
                array_split++;
                tot_sum=num;
            }
        }
        return array_split<=k;
    }
}