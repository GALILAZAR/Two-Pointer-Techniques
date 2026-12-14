class Solution {
    public int[] arrayRankTransform(int[] arr) {

        int sorted [] = arr.clone();
        Arrays.sort(sorted);

        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i<sorted.length; i++)
        {
           if(!map.containsKey(sorted[i]))
           {
                map.put(sorted[i],map.size()+1);
           }
        }
        for(int i = 0; i<arr.length; i++)
        {
             arr[i] = map.get(arr[i]);   
        }

        return arr;
        
    
    }
}