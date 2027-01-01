import java.math.BigInteger;
class Solution {
    public String kthLargestNumber(String[] nums, int k) {
        
        BigInteger [] arr = new BigInteger[nums.length];
        int index = 0;

        for(int i = 0; i<nums.length; i++)
        {
            arr[index] = new BigInteger(nums[i]);
            index++;
        }
        Arrays.sort(arr);
        String result = String.valueOf(arr[arr.length-k]);
        return result;


    }
}