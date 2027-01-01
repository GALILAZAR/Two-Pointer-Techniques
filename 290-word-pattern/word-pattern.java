class Solution {
    public boolean wordPattern(String pattern, String s) {
        
        String [] arr = s.trim().split("\\s+");
        Arrays.toString(arr);

        StringBuilder sb = new StringBuilder();
        int index = 0;
        Map<Character,Integer> map = new HashMap<>();

        for(int i = 0; i<pattern.length(); i++)
        {
            char ch = pattern.charAt(i);

            if(!map.containsKey(ch))
            {
                map.put(ch,index);
                index++;
            }
            sb.append(map.get(ch));
        }
        StringBuilder sb1 = new StringBuilder();
        int index1 = 0;
        Map<String,Integer> map1 = new HashMap<>();

        for(int i = 0; i<arr.length; i++)
        {
            if(!map1.containsKey(arr[i]))
            {
                map1.put(arr[i],index1);
                index1++;
            }
            sb1.append(map1.get(arr[i]));
        }

        String result1 = sb.toString();
        String result2 = sb1.toString();

        return result1.equals(result2);




        
    }
}