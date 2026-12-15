class Solution {
    public String predictPartyVictory(String senate) {
        Deque<Integer> rad=new ArrayDeque<>();
        Deque<Integer> dire=new ArrayDeque<>();
        for(int i=0;i<senate.length();i++){
            char ch=senate.charAt(i);
            if(ch=='R'){
                rad.offer(i);
            }
            else{
                dire.offer(i);
            }
        }
        int n=senate.length();
        while(!rad.isEmpty()&&!dire.isEmpty()){
            if(rad.peek()<dire.peek()){
                rad.offer(n++);
            }
            else{
                dire.offer(n++);
            }
            rad.poll();
            dire.poll();
        }
        return dire.isEmpty()?"Radiant":"Dire";
    }
}