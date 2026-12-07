class Solution {
    public int maxVowels(String s, int k) {
        String vowel="aeiou";
        int max=0;
        int cnt=0;
        for(int i=0;i<k;i++){
            char ch=s.charAt(i);
            if(vowel.contains(String.valueOf(ch))){
                cnt++;
            }
        }
        max=cnt;
        System.out.println(max);
        int left=0;
        for(int right=k;right<s.length();right++){
            char ch=s.charAt(right);
            int cntmax=max;
            if(vowel.contains(String.valueOf(ch))){
                cnt++;
            }
            if(vowel.contains(String.valueOf(s.charAt(left++)))){
                cnt--;
            }
            max=Math.max(cnt,max);
            System.out.println(max);
        }
        return max;
    }
}