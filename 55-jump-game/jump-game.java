class Solution {
    public boolean canJump(int[] nums) {

            int maxInt = 0; 

            for(int i = 0 ; i < nums.length ; i ++){

                if(i > maxInt){
                    return false ;
                }
                maxInt = Math.max(maxInt, i + nums[i]);
            }
        return true;

    }
}