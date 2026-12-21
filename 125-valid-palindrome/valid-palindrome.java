class Solution {
    public boolean isPalindrome(String s) {
        int n=s.length(),i=0,j=n-1;
        while(i<j){
            char c1=Character.toLowerCase(s.charAt(i));
            char c2=Character.toLowerCase(s.charAt(j));
            if(!Character.isLetterOrDigit(c1)) i++;
            else if(!Character.isLetterOrDigit(c2))j--;
            else if(c1!=c2)return false;
            else {
                i++;
                j--;
            }
        }
        return true;
    }
}