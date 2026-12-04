class Solution {
    public int longestNiceSubarray(int[] nums) {
            int left=0;
            int val=nums[0],maxLen=1,right=1;
            while(left<right&&right<nums.length){
                //check if the new element violates the current window if 1 then violating, 
                while(left<right&&(val&nums[right])!=0){
                    val=val^nums[left++];
                }
                val=val|nums[right];//add the element to the window
                maxLen=Math.max(right-left+1,maxLen);
                right++;
            }
            return maxLen;
    }
}