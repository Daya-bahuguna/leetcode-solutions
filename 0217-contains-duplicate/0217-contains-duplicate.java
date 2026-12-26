class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashMap<Integer,Integer> tag=new HashMap<>();
        for (int i=0;i<nums.length;i++){
            if(tag.containsKey(nums[i])){
                return true;
            }
            tag.put(nums[i],i);
        }
        return false;
    }
}