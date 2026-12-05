class Solution {
    public int expressiveWords(String s, String[] words) {
        int cnt=0;
        for(String word:words){
            if(strechy(s,word)){
                cnt++;
            }
        }
        return cnt;
    }
    public static boolean strechy(String s,String word){
        int left=0;int right=0;
        boolean b=true;
        while(left<s.length()&&right<word.length()){
            if(s.charAt(left)!=word.charAt(right)){
                return false;
                
            }
            char ch=s.charAt(left);
            int countS=0;
            while(left<s.length()&&s.charAt(left)==ch){
                left++;
                countS++;
            }
            int countW=0;
            while(right<word.length()&&word.charAt(right)==ch){
                countW++;
                right++;
            }
            if(countS<countW){
                return false;
                
            }
            if(countS<3&&countS!=countW){
                return false;
                
            }
        }
        return left==s.length()&&right==word.length();
    }
}