class Solution {
    public int expressiveWords(String s, String[] words) {
        //by expanding string in words array we can get s, to maintain s we can count s and expanding can be done with both left and right so the expanding can be done based on each characters like increasing order 3,6, check for each character in the 
        int cnt=0;
        //want to make like this for each charcter
        for(int i=0;i<words.length;i++){
            String word=words[i];
            boolean b=true;
            int left=0,right=0;
            while(left<s.length()&&right<word.length()){
                if(s.charAt(left)!=word.charAt(right)){
                    b=false;
                    break;
                }
                char ch=s.charAt(left);
                int cntS=0;
                while(left<s.length()&&s.charAt(left)==ch){
                    cntS++;
                    left++;
                }
                int cntW=0;
                while(right<word.length()&&word.charAt(right)==ch){
                    cntW++;
                    right++;
                }
                if(cntS<cntW){
                    b=false;
                    break;
                }
                if(cntS<3&&cntS!=cntW){
                    b=false;
                    break;
                }
            }
            if(b&&left==s.length()&&right==word.length()){
                cnt++;
            }
        }
    
            return cnt;
        }
        

    }