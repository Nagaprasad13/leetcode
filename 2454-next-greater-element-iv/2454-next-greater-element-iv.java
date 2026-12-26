class Solution {
    public int[] secondGreaterElement(int[] nums) {
        int[] ans=new int[nums.length];
        Arrays.fill(ans,-1);
        Stack<Integer> st=new Stack<>();//index waiting to find first greater element
        Stack<Integer> tmp=new Stack<>();//index that found the first greater element 
        for(int i=0;i<nums.length;i++){
            while(!tmp.isEmpty()&&nums[tmp.peek()]<nums[i]){
                ans[tmp.pop()]=nums[i];
            }
            Stack<Integer> transfer=new Stack<>();//to maintain order
            while(!st.isEmpty()&&nums[st.peek()]<nums[i]){
                transfer.push(st.pop());
            }
            while(!transfer.isEmpty()){
                tmp.push(transfer.pop());
            }
            st.push(i);
        }
        return ans;
    }
}