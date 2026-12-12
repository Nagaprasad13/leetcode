class Solution {
    public long subArrayRanges(int[] nums) {
        int[] PSE=new int[nums.length];
        int[] NSE=new int[nums.length];
        int[] PGE=new int[nums.length];
        int[] NGE=new int[nums.length];
        Stack<Integer> st=new Stack<>();
        for(int i=nums.length-1;i>=0;i--){
            while(!st.isEmpty()&&nums[st.peek()]>=nums[i]){
                st.pop();
            }
            NSE[i]=st.isEmpty()?nums.length:st.peek();
            st.push(i);
        }
        st.clear();
        for(int i=0;i<nums.length;i++){
            while(!st.isEmpty()&&nums[st.peek()]>nums[i]){
                st.pop();
            }
            PSE[i]=st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        st.clear();
        for(int i=nums.length-1;i>=0;i--){
            while(!st.isEmpty()&&nums[st.peek()]<=nums[i]){
                st.pop();
            }
            NGE[i]=st.isEmpty()?nums.length:st.peek();
            st.push(i);
        }
        st.clear();
        for(int i=0;i<nums.length;i++){
            while(!st.isEmpty()&&nums[st.peek()]<nums[i]){
                st.pop();
            }
            PGE[i]=st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        st.clear();
        long max=0,min=0;
        for(int i=0;i<nums.length;i++){
            long min_left=i-PSE[i];
            long min_right=NSE[i]-i;
            long max_left=i-PGE[i];
            long max_right=NGE[i]-i;
            max=max+(max_left*max_right*nums[i]);
            min+=(min_left*min_right*nums[i]);
        }
        return max-min;
    }
}