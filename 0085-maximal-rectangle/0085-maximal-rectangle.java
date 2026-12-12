class Solution {
    public int maximalRectangle(char[][] nums) {
        int[][] prefix=new int[nums.length][nums[0].length];
        for(int i=0;i<nums[0].length;i++){
            prefix[0][i]=nums[0][i]-'0';
        }
        for(int i=1;i<nums.length;i++){
            for(int j=0;j<nums[0].length;j++){
                if(nums[i][j]=='0'){
                    prefix[i][j]=0;
                }
                else{
                    prefix[i][j]+=prefix[i-1][j]+(nums[i][j]-'0');
                }
            }
        }
        int ans=0;
        for(int i=0;i<nums.length;i++){
            ans=Math.max(ans,largest_histogram_rectangle(prefix[i]));
        }
        return ans;
    }
    public static int largest_histogram_rectangle(int[] nums){
        int[] NGE=new int[nums.length];
        int[] PSE=new int[nums.length];
        Stack<Integer> st=new Stack<>();
        Stack<Integer> sq=new Stack<>();
        for(int i=0;i<nums.length;i++){
            while(!st.isEmpty()&&nums[st.peek()]>=nums[i]){
                st.pop();
            }
            PSE[i]=st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        for(int i=nums.length-1;i>=0;i--){
            while(!sq.isEmpty()&&nums[sq.peek()]>=nums[i]){
                sq.pop();
            }
            NGE[i]=sq.isEmpty()?nums.length:sq.peek();
            sq.push(i);
        }
        int maxArea=0;
        for(int i=0;i<nums.length;i++){
            int width=NGE[i]-PSE[i]-1;
            maxArea=Math.max(maxArea,width*nums[i]);
        }
        return maxArea;
    }
}