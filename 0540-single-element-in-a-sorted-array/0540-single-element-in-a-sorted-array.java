class Solution {
    public int singleNonDuplicate(int[] nums) {
        int left=0,right=nums.length-1;
        while(left<right){
            int mid=left+(right-left)/2;
            if(nums[mid-1]!=nums[mid]&&nums[mid+1]!=nums[mid]){
                return nums[mid];
            }
            else if(nums[mid-1]==nums[mid]){
                int len=mid-left+1;
                if(len%2==0){
                    left=mid+1;
                }
                else{
                    right=mid;
                }
            }
            else{
                int len=right-mid+1;
                if(len%2==0){
                    right=mid-1;
                }
                else{
                    left=mid;
                }
            }
        }
        return nums[left];
    }
}