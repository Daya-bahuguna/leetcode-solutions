class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> tag= new HashMap<>();
        //int value=1;
        for(int i=0; i<arr.length; i++){
            if(tag.containsKey(arr[i])){
                tag.put(arr[i],tag.get(arr[i])+1);
                //value++;
            }
            else{
                tag.put(arr[i], 1);
                //tag.remove(arr[i]);
                //value--;
            }
        }
        // for (String key:tag.keySet()){
        //     if(tag.get(key)==k){
        //         return key;
        //     }
        // }

        for(int i=0; i<arr.length; i++){
            if(tag.get(arr[i])==1){
                k--;
                if(k==0){
                    return arr[i];
                }
            }
        }

        return "";
    }
}