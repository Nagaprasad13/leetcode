class Solution {
    public int maxTaskAssign(int[] tasks, int[] workers, int pills, int strength) {
        Arrays.sort(tasks);
        Arrays.sort(workers);
        int left=0,right=Math.min(workers.length,tasks.length);
        while(left<=right){
            int mid=left+(right-left)/2;
            if(canAssign(tasks,workers,mid,pills,strength)){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        return right;
    }
    public static boolean canAssign(int[] tasks,int[] worker,int k,int pills,int strength){
        int j=worker.length-1;
        Deque<Integer> q=new ArrayDeque<>();
        for(int i=k-1;i>=0;i--){
            int task=tasks[i];
            while(j>=worker.length-k&&(long)worker[j]+strength>=task)
            {
                q.addLast(worker[j]);
                j--;
            }
            if(q.isEmpty()){
                return false;
            }
            if(q.peek()>=task){
                q.poll();
            }
            else{
                if(pills==0){
                    return false;
                }
                pills--;
                q.removeLast();
            }
        }
        return true;
    }
}