class Solution {
    public int minimumRecolors(String blocks, int k) {

        int min =0;

        for(int i=0;i<k;i++){

            if(blocks.charAt(i)=='W'){
                min++;
            }
        }
        int minRecolors=min;
        int right = k;
        while(right< blocks.length()){

            if(blocks.charAt(right-k)=='W')
            {
                min--;
            }
            if(blocks.charAt(right)=='W')
            {
                min++;
            }
        minRecolors = Math.min(minRecolors, min);
        right++;


        }

        return minRecolors;
        
    }
}