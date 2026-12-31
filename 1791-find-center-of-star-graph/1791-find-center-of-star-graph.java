class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> tag= new HashMap<>();
        int result=0;
        int n= edges.length;
        for (int i=0; i<edges.length; i++){
            for (int j=0; j<edges[i].length; j++){
                if(tag.containsKey(edges[i][j])){
                    tag.put(edges[i][j], tag.get(edges[i][j])+1);
                }
                else{
                    tag.put(edges[i][j], 1);
                }
            }
        }
        for(int key:tag.keySet()){
            if (tag.get(key)==n){
                result= key;
            }
        }
        return result;
    }
}