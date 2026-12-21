class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int total=0;
        int maxSum=Integer.MIN_VALUE,minEnding=0,maxEnding=0;
        int minSum=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            total+=nums[i];
            minEnding=Math.min(nums[i],nums[i]+minEnding);
            maxEnding=Math.max(nums[i],nums[i]+maxEnding);
            maxSum=Math.max(maxSum,maxEnding);
            minSum=Math.min(minSum,minEnding);
        }
        if(maxSum<0){
            return maxSum;
        }
        return Math.max(total-minSum,maxSum);
    }
}