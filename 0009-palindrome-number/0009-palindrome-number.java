class Solution {
    public boolean isPalindrome(int x) {
       if(x<0)
       return false;
       long sum=0;
       int num=x;
       while(x!=0)
       {
        sum=sum*10+x%10;
        x=x/10;
       }
       if(sum==num)
       return true;
       else 
       return false;
    }
}