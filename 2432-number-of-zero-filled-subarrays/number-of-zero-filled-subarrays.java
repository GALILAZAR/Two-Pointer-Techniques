class Solution {
    public long zeroFilledSubarray(int[] nums) {

        long count = 0;
        int zeros = 0;

        for(int i = 0; i<nums.length; i++)
        {
            if(nums[i] == 0)
            {
                zeros++;
            }
            else
            {
                zeros = 0;
            }
            count = count + zeros;
        }
        return count;
    }
}