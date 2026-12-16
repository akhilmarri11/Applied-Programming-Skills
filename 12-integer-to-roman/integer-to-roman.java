class Solution {
    public String intToRoman(int num) {
        int[] arr = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] str = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        String str_2="";
        
        for(int i = 0;i<arr.length;i++){
            while(num >= arr[i]){
                num = num - arr[i];
               str_2 = str_2 + str[i];


            }
        }
        return str_2;
    }
}        