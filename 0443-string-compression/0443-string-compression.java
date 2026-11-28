class Solution {
    public int compress(char[] chars) {
        StringBuilder str=new StringBuilder();
        int st=0;
        while(st<chars.length){
            char ch=chars[st];
            int count=0;
            str.append(ch);
            while(st<chars.length&&ch==chars[st]){
                st++;
                count++;
            }
            if(count!=1){
                str.append(count);
            }
        }
        String res=str.toString();
        int i=0;
        for(char ch:res.toCharArray()){
            chars[i++]=ch;
        }
        return res.length();

    }
}