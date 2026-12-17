class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int max=0,sum=0,left=0;
        for(int i=0;i<nums.length;i++){
            while(set.contains(nums[i])){
                set.remove(nums[left]);
                sum-=nums[left++];
            }
            set.add(nums[i]);
            sum+=nums[i];
            max=Math.max(sum,max);
        }
        return max;
    }
}