class Solution {
    public boolean isArmstrong(int n) {
        if(n<0){
            return false;
        }
        
        int sum = 0;
        int count = 0;
        int original = n;
        
        int temp = n;
        // count digit 
        do{
            count++;
            temp = temp / 10;
        }
        while(temp >0);
        temp = n;
         // calculating armstrong sum
         while(temp>0){
             int digit = temp % 10;
             sum += (int) Math.pow(digit,count);
             temp = temp / 10;
         }
         return sum == original;

    }
}
