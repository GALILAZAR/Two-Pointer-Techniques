class Solution {
    public int heightChecker(int[] heights) {


        int sorted [] = heights.clone();
        Arrays.sort(sorted);

        int i = 0;
        int j = 0;
        int count = 0;

        while(i < heights.length && j < sorted.length)
        {
            if(heights[i]  == sorted[j])
            {
                i++;
                j++;
            }
            else
            {
                count++;
                i++;
                j++;

            }
        }
        return count;
    }
}