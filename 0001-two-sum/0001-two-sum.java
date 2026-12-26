class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] result= new int[2];
        HashMap<Integer,Integer> tag=new HashMap<>();

        for(int i=0; i<nums.length;i++){
            int need= target-nums[i];
            if(tag.containsKey(need)){
                result[0]=tag.get(need);
                result[1]=i;
                return result;

            }
            tag.put(nums[i],i);
        }
        return result;

    }
}