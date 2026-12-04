class Solution {
    public int firstMatchingIndex(String s) {
        int index=Integer.MAX_VALUE;
        int n=s.length();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==s.charAt(n-i-1)){
                index=Math.min(i,index);
            }
        }
        return index==Integer.MAX_VALUE?-1:index;
    }
}