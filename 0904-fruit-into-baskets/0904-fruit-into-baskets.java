class Solution {
    public int totalFruit(int[] fruits) {
        int l=0;
        int r=0;
        int basket=0;
        int maxLen=0;

        int[] hash = new int[fruits.length];

        while(r<fruits.length)
        {
                if( hash[fruits[r]] ==0)
                {
                    hash[fruits[r]]++;
                    basket++;
                }else{
                     hash[fruits[r]]++;
                }

                if(basket>2){

                    if(hash[fruits[l]]==1 )
                    {
                          basket--;
                          hash[fruits[l]]--;
                    }else{
                    hash[fruits[l]]--;
                    
                    }
                    l++;
                   
                }
               
                maxLen = Math.max((r-l+1),maxLen);
                r++;
          
        }
        return maxLen;
        
    }
}