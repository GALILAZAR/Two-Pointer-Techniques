class Solution {
    public int removeDuplicates(int[] nums) {

        Set<Integer> set = new LinkedHashSet<>();

        for(int i = 0; i<nums.length; i++)
        {
            set.add(nums[i]);
        }
        List<Integer> list = new ArrayList<>(set);
        int index = 0;

        for(int i = 0; i<list.size(); i++)
        {
            nums[index] = list.get(i);
            index++;
        }

        return list.size();

    }
    
}