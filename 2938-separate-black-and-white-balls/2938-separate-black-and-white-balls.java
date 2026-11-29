class Solution {
    public long minimumSteps(String s) {
        long count=0,ans=0;
        char[] str=s.toCharArray();
        for(int i=s.length()-1;i>=0;i--){
            char ch=str[i];
            if(ch=='0'){
                count++;
            }
            if(ch=='1'){
                ans+=count;
            }
        }
        return ans;
    }
}