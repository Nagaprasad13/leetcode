class Solution {
    public int sumSubarrayMins(int[] nums) {
        int[] PSE=new int[nums.length];
        int[] NSE=new int[nums.length];
        Stack<Integer> s1=new Stack<>();
        Stack<Integer> s2=new Stack<>();
        for(int i=0;i<nums.length;i++){
            while(!s1.isEmpty()&&nums[s1.peek()]>=nums[i]){
                s1.pop();
            }
            PSE[i]=s1.isEmpty()?-1:s1.peek();
            s1.push(i);
        }
        for(int i=nums.length-1;i>=0;i--){
            while(!s2.isEmpty()&&nums[s2.peek()]>nums[i]){
                s2.pop();
            }
            NSE[i]=s2.isEmpty()?nums.length:s2.peek();   
            s2.push(i);     
        }
        long sum=0;
        long mod=1000000007;
        for(int i=0;i<nums.length;i++){
            long left=i-PSE[i];
            long right=NSE[i]-i;
            long con=(long)nums[i]*left*right;
            sum=(sum+con)%mod;
        }
        return (int) sum;
    }
}