class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap <Character,Integer> tag= new HashMap<>();
        if(s.length()!=t.length()){
            return false;
        }
        else{
            char[] ch1 = s.toCharArray();
            Arrays.sort(ch1);
            String ns = new String(ch1);
            char[] ch2 = t.toCharArray();
            Arrays.sort(ch2);
            String nt = new String(ch2);
            if(ns.equals(nt)){
                return true;
            }
        }
        return false;
    }
}