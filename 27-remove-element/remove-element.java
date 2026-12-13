class Solution {
    public int removeElement(int[] nums, int val) {
        List<Integer> list = new ArrayList<>();

        for(int i = 0; i<nums.length; i++)
        {
            if(nums[i] != val)
            {
                list.add(nums[i]);
            }
        }
       int index = 0;
       for(int i = 0; i<list.size(); i++)
       {
            nums[index] = list.get(i);
            index++;
       }
       return list.size();
    }
}