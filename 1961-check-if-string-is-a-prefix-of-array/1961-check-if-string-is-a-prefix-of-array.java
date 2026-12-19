class Solution {
    public boolean isPrefixString(String s, String[] words) {
        //HashSet<String> set1=new HashSet<>();
        HashSet<String> set=new HashSet<>();
        String prefix="";
        String prefix2="";
        for(int i=0;i<words.length;i++){
            prefix+=words[i];
            set.add(prefix);
        }
        if(set.contains(s)){
            return true;
        }
        return false;
    }
}