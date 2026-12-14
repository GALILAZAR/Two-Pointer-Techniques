class Solution {
    public boolean uniqueOccurrences(int[] arr) {
       
       Map<Integer,Integer> map = new HashMap<>();
       for(int i = 0; i<arr.length; i++)
       {
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
       }
        int result [] = new int[map.size()];
        int index = 0;
        boolean found = false;
        for(int value : map.values())
        {
                result[index] = value;
                index++;
        }
       Arrays.sort(result);

       for(int i = 0; i<result.length-1; i++)
       {
        if(result[i] == result[i+1])
        {
            return false;
        }
       }
       return true;
       

    }
}