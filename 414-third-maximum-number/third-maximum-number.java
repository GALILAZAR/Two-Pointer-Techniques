class Solution {
    public int thirdMax(int[] nums) {

        Set <Integer> set = new TreeSet<>();

        for(int i = 0; i<nums.length; i++)
        {
            set.add(nums[i]);
        }

        Integer arr [] = set.toArray(new Integer[0]);

        if(arr.length <= 2)
        {
            return arr[arr.length-1];
        }
        return arr[arr.length-3];
        
    }
}