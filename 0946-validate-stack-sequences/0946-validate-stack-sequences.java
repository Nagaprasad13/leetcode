class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        Stack<Integer> st=new Stack<>();
        int left=0;
        for(int i=0;i<pushed.length;i++){
            while(!st.isEmpty()&&st.peek()==popped[left]&&left<popped.length){
                st.pop();
                left++;
            }
            st.push(pushed[i]);
        }
        while(!st.isEmpty()&&st.peek()==popped[left]&&left<popped.length){
                st.pop();
                left++;
        }
        return st.isEmpty();
    }
}