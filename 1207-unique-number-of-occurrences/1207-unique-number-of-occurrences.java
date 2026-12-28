class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer,Integer> tag= new HashMap<>();
        for (int i=0 ; i<arr.length; i++){
            if(tag.containsKey(arr[i])){
                tag.put(arr[i],tag.get(arr[i])+1);
            }
            else{
                tag.put(arr[i],1);
            }
        }
        Arrays.sort(arr);
        ArrayList<Integer> yo = new ArrayList<>();
        for(int i=0; i<arr.length; i++){
            while(yo.contains(arr[i])==false){
                yo.add(arr[i]);
            }
        }
        for (int i=0; i<yo.size(); i++){
            for(int j=i+1; j<yo.size(); j++){
                if(tag.get(yo.get(i)).equals(tag.get(yo.get(j)))){
                    return false;
                }
            }
        }
        return true;
    }
}