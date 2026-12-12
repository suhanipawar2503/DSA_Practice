class Solution {
    public int kthFactor(int n, int k) {

        return fact(n , k , 1);
        
    }

    public int fact(int n , int k, int i){
        if(n%i==0)
        {
            if(k==1){
                return i;
            }
            if(i==n && k!=1)
            {
                return -1;
            }
            k--;
        }

        return fact(n, k, ++i);
    }
}