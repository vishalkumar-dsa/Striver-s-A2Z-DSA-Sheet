class Solution {
    public int largestDigit(int n) {
        int n = Math.abs(n);

        int max = 0;
        while (n>0){
           int digit = n%10;
            if(digit > max ){
                max = digit;
            }
            n = n/10;

        }
        return max;

    }
}
