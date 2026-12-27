class Solution {
    public boolean isAnagram(String s, String t) {

        HashMap <Character,Integer> tag_1 = new HashMap<>();
        HashMap <Character,Integer> tag_2 = new HashMap<>();
        
        if(s.length()!=t.length()){
            return false;
        }
        else{
            
            for (int i=0; i<s.length(); i++){
                if(tag_1.containsKey(s.charAt(i))){
                    tag_1.put(s.charAt(i),tag_1.get(s.charAt(i))+1);
                }
                else{
                    tag_1.put(s.charAt(i),1);
                }
            }

            for (int j=0; j<t.length(); j++){
                if(tag_2.containsKey(t.charAt(j))){
                    tag_2.put(t.charAt(j),tag_2.get(t.charAt(j))+1);
                }
                else{
                    tag_2.put(t.charAt(j),1);
                }
            }



            // int c=0;
            // for (int k=0; k<s.length(); k++){
                
            //     if(tag_1.containsKey(s.charAt(k)) && tag_2.containsKey(t.charAt(k))){
            //         int freq1=tag_1.get(s.charAt(k));
            //         int freq2=tag_2.get(t.charAt(k));
            //         if(freq1==freq2){
            //             c++;
            //         }
            //     }
            // }

            // if(c==s.length()){
            //     return true;
            // }
        
        }
        return tag_1.equals(tag_2);
    }
}