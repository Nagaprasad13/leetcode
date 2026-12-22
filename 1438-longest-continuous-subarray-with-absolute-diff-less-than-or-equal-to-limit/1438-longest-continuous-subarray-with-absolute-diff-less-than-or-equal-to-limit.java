class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> min=new ArrayDeque<>();
        Deque<Integer> max=new ArrayDeque<>();
        int left=0,maxlen=0;
        for(int right=0;right<nums.length;right++){
            while(!min.isEmpty()&&nums[min.peekLast()]>=nums[right]){
                min.removeLast();
            }
            min.offer(right);
            while(!max.isEmpty()&&nums[max.peekLast()]<=nums[right]){
                max.removeLast();
            }
            max.offer(right);
            while(!min.isEmpty()&&!max.isEmpty()&&nums[max.peek()]-nums[min.peek()]>limit){
                if(!min.isEmpty()&&min.peek()==left){
                    min.poll();
                }
                if(!max.isEmpty()&&max.peek()==left){
                    max.poll();
                }
                left++;
            }
            maxlen=Math.max(maxlen,right-left+1);
        }
        return maxlen;
        
    }
}