class Solution {
    public int numberOfWeakCharacters(int[][] properties) {
        Arrays.sort(properties,(a,b)->
        {
            if(a[0]==b[0]){
                 return Integer.compare(a[1],b[1]);
            }
            return Integer.compare(b[0],a[0]);
        });
        Stack<Integer> q=new Stack<>();
        int weak=0;
        int n=properties.length;
        for(int i=n-1;i>=0;i--){
            int def=properties[i][1];
            if(q.isEmpty()){
                q.push(def);
            }
            else{ 
                while(!q.isEmpty()&&q.peek()<def){
                    q.pop();
                    weak++;
                }
                q.push(def);    
            }
        }
        return weak;
    }
}