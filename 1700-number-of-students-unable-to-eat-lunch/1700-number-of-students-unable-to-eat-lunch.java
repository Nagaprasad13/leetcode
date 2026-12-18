class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Deque<Integer> q=new ArrayDeque<>();
        for(int i=0;i<students.length;i++){
            q.offer(students[i]);
        }
        int i=0,count=0;//count indicates the number of student doesnot what the top sandwiches,count indicates that number of student doesnot want the top food in the given stack
        while(!q.isEmpty()&&count<q.size()){
            int stu=q.poll();
            if(stu==sandwiches[i]){
                count=0;
                i++;
            }
            else{
                q.offer(stu);
                count++;
            }
        }
        return q.size();
    }
}