class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Deque<Integer> q=new ArrayDeque<>();
        for(int i=0;i<tickets.length;i++){
            q.offer(i);
        }
        int seconds=0;
        while(!q.isEmpty()){
            int customer=q.poll();
            tickets[customer]--;
            seconds++;
            if(customer==k&&tickets[customer]==0){
                break;
            }
            if(tickets[customer]>0){
                q.offer(customer);
            }
            
        }
        return seconds;
    }
}