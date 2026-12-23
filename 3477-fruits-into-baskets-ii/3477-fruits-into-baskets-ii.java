class Solution {
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {

        int count = 0;
        int max=0;
        for(int i=0;i<fruits.length;i++){

            int j=0;
            for( j=0;j<baskets.length;j++){

                if(baskets[j]>=fruits[i])
                {

                    baskets[j]=0;
                    
                    break;
                }
               
            }
            if(j==baskets.length){
                count++;
            }

        }
        return count;
        
    }
}