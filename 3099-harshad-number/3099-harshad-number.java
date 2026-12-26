class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int n = x;
        int rem = 0;
        while(n>0){
            int res = n%10;
            rem = rem + res;
            n = n/10;
        }
        if(x%rem == 0){
            return rem;
        }
        else return -1;
    }
}