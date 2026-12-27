class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character,Integer> tag=new HashMap<>();
        for (int i=0; i<s.length();i++){
            if(tag.containsKey(s.charAt(i))){
                tag.put(s.charAt(i),tag.get(s.charAt(i))+1);
            }
            else{
                tag.put(s.charAt(i),1);
            }
        }
        for (int j=0; j<s.length();j++){
            if(tag.get(s.charAt(j))==1) return j;

        }
        return -1;
    }
}