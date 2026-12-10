class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int row=mat.length; 
        int col=mat[0].length;
        List<Integer> helper=new ArrayList<>();
        for(int d=0;d<row+col-1;d++){
            List<Integer> temp=new ArrayList<>();
            for(int i=0;i<row;i++){
                for(int j=0;j<col;j++){
                    if(i+j==d){
                        temp.add(mat[i][j]);
                    }
                }
                
            }
            if(d%2==0){
                Collections.reverse(temp);
            }
            for(int num:temp){
                helper.add(num);
            }
        }
        int i=0;
        int[] ans=new int[helper.size()];
        for(int num:helper){
            ans[i++]=num;
        }
        return ans;
        }
}