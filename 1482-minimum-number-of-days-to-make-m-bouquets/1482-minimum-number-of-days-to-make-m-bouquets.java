class Solution {
    public int minDays(int[] bloomDay, int m, int k) {

        if(bloomDay.length <((long) m*k))
        {
            return -1;
        }

        int low=min(bloomDay) , high=max(bloomDay), mid;

        while(low<=high){

            mid = low+(high-low)/2;

            if( isPossible( bloomDay, m,k, mid))
            {
                high=mid-1;
            }
            else{
                low=mid+1;
            }
            

        }
        return low;
        
    }

    public boolean isPossible(int[] bloomDay, int m, int k, int day){

     int cnt=0, n=0;

        for(int x: bloomDay){
            
            if(x<=day)
            {
                cnt++;
            }
            else{
                n+=cnt/k;
                cnt=0;
            }
        }
        n+=cnt/k;

        return (n>=m);
    }

    public int min (int[] bloomDay){

        int min=Integer.MAX_VALUE;;

        for(int x: bloomDay)
        {
                min = Math.min(min,x);
        }
        return min;

    }
      public int max (int[] bloomDay){

        int max=Integer.MIN_VALUE;

        for(int x: bloomDay)
        {
                max = Math.max(max,x);
        }
        return max;

    }
}