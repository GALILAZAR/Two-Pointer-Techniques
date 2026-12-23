class Solution {
    public String replaceDigits(String s) {
        
        char [] arr = s.toCharArray();

        for(int i = 1; i< arr.length; i= i+2)
        {
            int current = arr[i] - '0';

            arr[i] =(char) (arr[i-1] + current); 
        }
        return new String(arr);
    }
}