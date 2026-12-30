class Solution {
    public String[] findWords(String[] words) {
        boolean[] valid=new boolean[words.length];
        int count=0;
        for(int i=0; i<words.length; i++){
            String word= words[i].toLowerCase();
            int c1=0, c2=0, c3=0;

            for(int j=0; j<word.length(); j++){
                char ch= word.charAt(j);

                if(ch == 'q' || ch == 'w' || ch == 'e' || ch == 'r' || ch == 't' ||
                    ch == 'y' || ch == 'u' || ch == 'i' || ch == 'o' || ch == 'p'){
                        c1++;
                }

                else if(ch == 'a' || ch == 's' || ch == 'd' || ch == 'f' || ch == 'g' ||
                    ch == 'h' || ch == 'j' || ch == 'k' || ch == 'l'){
                        c2++;
                }
                else{
                    c3++;
                }
            }

            if(c1==word.length() || c2==word.length() || c3==word.length()){
                valid[i]=true;
                count++;
            }
        }

        String[] result= new String[count];
        int k=0;
        for(int i=0; i<words.length; i++){
            if(valid[i]){
                result[k]=words[i];
                k++;
            }
        }
        return result;
    }
} 