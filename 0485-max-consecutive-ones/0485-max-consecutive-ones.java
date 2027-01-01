class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int c=0;
        int max=0;
        for (int i=0; i<nums.length; i++){
            c=(c+nums[i])*nums[i];
                if(c>max){
                    max=c;
                }
            }
              
            //else{
                //c=0;
            //}
        
        return max;
    }
}