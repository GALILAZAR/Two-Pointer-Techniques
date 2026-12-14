class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {

        List <Integer> list = new ArrayList<>();

        for(int i = 0; i<arr1.length; i++)
        {
            list.add(arr1[i]);
        }
        int result [] = new int [arr1.length];
        int index = 0;
        for(int i = 0; i<arr2.length; i++)
        {
            while(list.contains(arr2[i]))
            {
                    result[index] = arr2[i];
                    index++;
                    list.remove(Integer.valueOf(arr2[i]));
            }
        }
        Collections.sort(list);
        for(int i = 0; i<list.size(); i++)
        {
            result[index] = list.get(i);
            index++;
        }
        return result;
        
    }
}