class Solution {
    public boolean isAnagram(String s, String t) {
        // if(s.length()!=t.length())return false;
        // HashMap<Character,Integer> m1 = new HashMap<>();
        // HashMap<Character,Integer> m2 = new HashMap<>();
        // for(char x:s.toCharArray()){
        //     if(!m1.containsKey(x)) m1.put(x,1);
        //     else m1.put(x,m1.get(x)+1);
        // }
        // for(char x:t.toCharArray()){
        //     if(!m2.containsKey(x)) m2.put(x,1);
        //     else m2.put(x,m2.get(x)+1);
        // }
        // for(char key:m1.keySet()){
        //     int v1 = m1.get(key);
        //     if(!m2.containsKey(key))return false;
        //     int v2 = m2.get(key);
        //     if(v1!=v2)return false;
        // }
        // return true;
        int n=s.length(),m=t.length();
        if(n!=m)return false;
        char[] a1 = s.toCharArray();
        char[] a2 = t.toCharArray();
        Arrays.sort(a1);
        Arrays.sort(a2);
        int i=0,j=0;
        while(i<n && j<m){
            if(a1[i]!=a2[j])return false;
            else {
                i++;
                j++;
            }
        }
        return true;
    }
}