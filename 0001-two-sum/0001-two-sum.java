class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] result= new int[2];
        HashMap<Integer,Integer> tag=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            tag.put(nums[i],i);
        }
        for(int j=0;j<nums.length-1;j++){
            int index1=j;
            if(tag.containsKey(target-nums[j])){
                int index2=tag.get(target-nums[j]);
                if(index2!=j){
                    result[0]=j;
                    result[1]=index2;
                    return result;
                }
               
            }
                     
        }
        return result;
    }
}