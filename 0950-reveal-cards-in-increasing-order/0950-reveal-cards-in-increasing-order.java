class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        int[] ans=new int[deck.length];
        Deque<Integer> q=new ArrayDeque<>();
        for(int i=0;i<deck.length;i++){
            q.offer(i);
        }
        Arrays.sort(deck);
        for(int num:deck){
            int index=q.poll();
            ans[index]=num;
            if(!q.isEmpty()){
                q.offer(q.poll());
            }
        }
        return ans;
    }
}