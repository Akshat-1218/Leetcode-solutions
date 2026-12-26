class Solution {
    public boolean isPalindrome(int x) {
        int n = x;
        int res = 0;
        while(n>0){
            int rem = n%10;
            res = res *10 + rem;
            n = n/10;
        }
        if(res == x){
            return true;
        }
        else return false;
    }
}