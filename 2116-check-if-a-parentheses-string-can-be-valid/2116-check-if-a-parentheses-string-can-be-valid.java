class Solution {
    public boolean canBeValid(String s, String locked) {
        if(s.length()%2!=0){
            return false;
        }
        Stack<Integer> openstack=new Stack<>();
        Stack<Integer> unlocked =new Stack<>();
        for(int i=0;i<s.length();i++){
            char access=locked.charAt(i);
            if(access=='0'){
                unlocked.push(i);
            }
            else if(s.charAt(i)=='('){
                openstack.push(i);
            }
            else{
                if(!openstack.isEmpty()){
                    openstack.pop();
                }
                else if(!unlocked.isEmpty()){
                    unlocked.pop();
                }
                else{
                    return false;
                }
            }
        }
        while(!openstack.isEmpty()&&!unlocked.isEmpty()){
            if(openstack.peek()<unlocked.peek()){
                openstack.pop();
                unlocked.pop();
            }
            else{
                return false;
            }
        }
        return openstack.isEmpty();
    }
}