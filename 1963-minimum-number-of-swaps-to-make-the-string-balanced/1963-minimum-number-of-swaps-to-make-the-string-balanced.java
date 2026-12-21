class Solution {
    public int minSwaps(String s) {
        Stack<Integer> opening=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='['){
                opening.push(i);
            }
        }
        int swap=0;
        int balance=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='['){
                balance++;
            }
            else{
                balance--;
                if(balance<0){
                    opening.pop();
                    swap++;
                    balance=1;
                }
            }
        }
        return swap;
    }
}