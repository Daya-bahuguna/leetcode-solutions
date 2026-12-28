class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> tag=new HashMap<>();
        for (int i=0; i<nums.length; i++){
            if(tag.containsKey(nums[i])){
                tag.put(nums[i],tag.get(nums[i])+1);
            }
            else{
                tag.put(nums[i],1);
            }
        }
        for (int i=0; i<nums.length; i++){
            if(tag.get(nums[i])>nums.length/2){
                return nums[i];
            }
        }
        return -1;
    }
}