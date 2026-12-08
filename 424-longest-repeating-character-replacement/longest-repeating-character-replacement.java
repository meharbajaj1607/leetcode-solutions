class Solution {
    public int characterReplacement(String s, int k) {
        int m=0,left=0,l=0;
        int[] freq=new int [26];
        for(int right=0;right<s.length();right++){
            //count freq
            char ch = s.charAt(right);
            freq[ch - 'A']++;
            m = Math.max(m, freq[ch - 'A']);
            while((right-left+1)-m>k){
                freq[s.charAt(left) - 'A']--;
                left++;
            }
            l=Math.max(l,right-left+1);
        }
        return l;
    }
}