class Solution {
    public int[] getAverages(int[] nums, int k) {
        if(k==0){
            return nums;
        }
        int[] ans=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            ans[i]=-1;
        }
        int left =0;
        long sum=0;
        if(k>nums.length||2*k>=nums.length){
            return ans;
        }
        int j=k;
        for(int i=0;i<=2*k;i++){
            sum+=nums[i];
        }
        for(int i=2*k;i<nums.length;i++){
            long avg=sum/(i-left+1);
            ans[j++]=(int)avg;
            sum-=nums[left++];
            if(i<nums.length-1){
                sum+=nums[i+1];
            }
        }
        return ans;
    }
}