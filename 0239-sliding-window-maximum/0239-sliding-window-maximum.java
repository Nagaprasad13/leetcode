class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        if(k==1){
            return nums;
        }
        Deque<Integer> q=new LinkedList<>();
        List<Integer> lst=new ArrayList<>();
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            while(!q.isEmpty()&&nums[q.peekLast()]<=nums[i]){
                q.removeLast();
            }
            q.add(i);
            if(!q.isEmpty()&&q.peek()<=i-k){
                q.poll();
            }
            if(i>=k-1){
                lst.add(nums[q.peek()]);
            }
        }
        int[] ans=new int[lst.size()];
        for(int i=0;i<lst.size();i++){
            ans[i]=lst.get(i);
        }
        return ans;
    }
}