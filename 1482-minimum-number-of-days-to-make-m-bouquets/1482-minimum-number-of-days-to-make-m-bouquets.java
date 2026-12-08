class Solution {
    public int minDays(int[] nums, int m, int k) {
        int left=1,right=Integer.MIN_VALUE;
        for(int num:nums){
            right=Math.max(right,num);
        }
        int ans=-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(bouquets_formation(nums,m,k,mid)){
                ans=mid;
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return ans;
    }
    public static boolean bouquets_formation(int[] nums,int m,int k,int day_limit){
        int tot_flowers=0;
        int tot_bouquets=0;
        for(int num:nums){
            if(num<=day_limit){
                tot_flowers++;
            }
            else{
                tot_flowers=0;
            }
            if(tot_flowers==k){
                tot_flowers=0;
                tot_bouquets++;
            }
        }
        return tot_bouquets>=m;
    }
}