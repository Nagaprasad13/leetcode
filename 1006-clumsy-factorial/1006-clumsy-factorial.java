class Solution {
    public int clumsy(int n) {
        Stack<Integer> operrands=new Stack<>();
        int operator=0;
        operrands.push(n);
        n--;
        while(n!=0){
            if(operator==0){
                int a=operrands.pop();
                operrands.push(n*a);
            }
            else if(operator==1){
                int a=operrands.pop();
                operrands.push(a/n);
            }
            else if(operator==2){
                operrands.push(n);
            }
            else{
                operrands.push(-n);
            }
            operator=(operator+1)%4;
            n--;
        }
        int ans=0;
        while(!operrands.isEmpty()){
            ans+=operrands.pop();
        }
        return ans;
    }
}