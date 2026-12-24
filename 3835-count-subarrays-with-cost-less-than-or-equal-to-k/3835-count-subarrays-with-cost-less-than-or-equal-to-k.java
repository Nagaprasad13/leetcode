class Solution {
    public long countSubarrays(int[] nums, long k) {
        long count=0;
        int left=0;
        Deque<Integer> min=new ArrayDeque<>();
        Deque<Integer> max=new ArrayDeque<>();
        for(int right=0;right<nums.length;right++){
            while(!min.isEmpty()&&nums[min.peekLast()]>=nums[right]){
                min.removeLast();
            }
            min.offer(right);
            while(!max.isEmpty()&&nums[max.peekLast()]<=nums[right]){
                max.removeLast();
            }
            max.offer(right);
            while(left<=right&&!min.isEmpty()&&!max.isEmpty()&&((long)nums[max.peek()]-nums[min.peek()])*(right-left+1)>k){
                if(!min.isEmpty()&&min.peek()==left){
                    min.poll();
                }
                if(!max.isEmpty()&&max.peek()==left){
                    max.poll();
                }
                left++;
            }
            count+=(right-left+1);
        }
        return count;
    }
}