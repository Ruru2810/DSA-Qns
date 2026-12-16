class Solution {
    public boolean isPalindrome(int x) {
        int n=x;
        int rev=0,rem;
        while(x>0){
            rem=x%10;
            rev=rev*10+rem;
            x/=10;
        }
        return n==rev;
    }
}