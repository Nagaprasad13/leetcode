class Solution {
    public int minimumAverageDifference(int[] nums) {
        if(nums.length==1){
            return 0;
        }
        long first=nums[0];
        long last=0;
        int left=1;
        for(int i=nums.length-1;i>0;i--){
            last+=nums[i];
        }
    
        int n=nums.length-1;
        long[] ans=new long[nums.length];
        ans[0]=Math.abs(first-(last/(nums.length-left)));
        int right=1;
        while(right<nums.length-1&&left<nums.length-1){
            first+=nums[left];
            last-=nums[left];
            System.out.println(first);
            System.out.println(last);
            left++;
            ans[right++]=Math.abs((first/left)-last/(nums.length-left));   
        }
        first+=nums[left];
        last-=nums[left];
        left++;
        ans[ans.length-1]=Math.abs((first/left));
        System.out.println(Arrays.toString(ans));
        int max_idx=0;
        for(int i=1;i<ans.length;i++){
            if(ans[i]<ans[max_idx]){
                max_idx=i;
            }
        }
        return max_idx;
    }
}