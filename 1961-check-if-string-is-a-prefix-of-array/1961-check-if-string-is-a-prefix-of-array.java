class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String yo = "";
        for (int i=0; i<words.length; i++){
            if(yo.length()<s.length()){
                yo+=words[i];
            }
        }
        return yo.equals(s);
    }
}