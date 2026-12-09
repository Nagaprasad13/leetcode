class Solution {
    public int findKthPositive(int[] nums, int k) {
        int left=1;
        int right=nums.length+k;
        int ans=right;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(count_missing(nums,mid,k)){
                ans=mid;
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return ans;
    }
    public static boolean count_missing(int[] nums,int limit,int k){
        int[] fre=new int[limit+1];
        for(int num:nums){
            if(num<=limit){
                fre[num]++;
            }
        }
        System.out.println(Arrays.toString(fre));
        int count=0;
        for(int i=1;i<fre.length;i++){
            if(fre[i]==0){
                count++;
            }
        }
        System.out.println(count);
        return count>=k;
    }
}