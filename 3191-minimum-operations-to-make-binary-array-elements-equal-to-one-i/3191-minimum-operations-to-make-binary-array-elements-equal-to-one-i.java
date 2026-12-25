class Solution {
    public int minOperations(int[] nums) {
        Deque<Integer> q=new ArrayDeque<>();
        int i=0,times=0;
        while(i<nums.length||!q.isEmpty()){
            while(i<nums.length&&q.size()<3){
                q.offer(nums[i]);
                i++;
            }
            System.out.println(q);
            if(q.peek()==0&&q.size()<3){
                return -1;
            }
            if(q.peek()==0){
                int j=3;
                while(j>0){
                    if(q.peek()==0){
                        q.poll();
                        q.offer(1);
                    }
                    else{
                        q.poll();
                        q.offer(0);
                    }
                    j--;
                }
                times++;
            }
            while(!q.isEmpty()&&q.peek()==1){
                q.poll();
            } 
        }
        //System.out.println(q);
        return times;
    }
}