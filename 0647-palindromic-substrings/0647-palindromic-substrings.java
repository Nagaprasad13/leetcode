class Solution {
    public int countSubstrings(String s) {
        int i=0;
        int count=0;
        while(i<s.length()){
            int left=i,right=i;
            while(left>=0&&right<s.length()&&s.charAt(left)==s.charAt(right)){
                count++;
                left--;
                right++;
            }
            left=i;right=i+1;
            while(left>=0&&right<s.length()&&s.charAt(left)==s.charAt(right)){
                count++;
                left--;
                right++;
            }
            i++;
    
        }
        return count;
        }
    }