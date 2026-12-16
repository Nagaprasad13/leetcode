class RecentCounter {
    Deque<Integer> q=new ArrayDeque<>();
    public RecentCounter() {
        this.q=q;
    }
    public int ping(int t) {
        int st=t-3000;
        q.offer(t);
        while(!q.isEmpty()&&q.peek()<st){
            q.poll();
        }
        return q.size();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */