class Solution {
    public boolean checkInclusion(String c1, String c2) {
        if(c1.length()>c2.length()){
            return false;
        }
        char[] s1=c1.toCharArray();
        char[] s2=c2.toCharArray();
        int[] map1=new int[26];
        int[] map2=new int[26];
        for(int i=0;i<s1.length;i++){
            char ch=s1[i];
            map1[ch-'a']++;
        }
        for(int i=0;i<s1.length;i++){
            map2[s2[i]-'a']++;
        }
        if(Arrays.equals(map1,map2)){
            return true;
        }
        int left=0;
        for(int right=s1.length;right<s2.length;right++){
            map2[s2[left++]-'a']--;
            map2[s2[right]-'a']++;
            if(Arrays.equals(map1,map2)){
                return true;
            }
        }
        ///System.
        return false;
    }
}