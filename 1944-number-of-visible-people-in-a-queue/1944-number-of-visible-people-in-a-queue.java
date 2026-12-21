class Solution {
    public int[] canSeePersonsCount(int[] nums) {
        int[] ans=new int[nums.length];
        Stack<Integer> st=new Stack<>();
        for(int i=nums.length-1;i>=0;i--){
            while(!st.isEmpty()&&nums[st.peek()]<=nums[i]){ 
                st.pop();
                ans[i]++;//used to count the number of person visible,popped person is number of person visible to current person
            }
            if(!st.isEmpty()){
                ans[i]++;
            }
            st.push(i);
        }
        return ans;
    }
}