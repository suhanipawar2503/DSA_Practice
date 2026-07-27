class Solution {
    public int findPeakElement(int[] arr) {
        //   int n=arr.length;
        
        // for(int i=0;i<n;i++)
        // {
        //     if(i==0 && arr[i]>arr[i+1] )
        //     {
        //         return i;
        //     }
        //     if(i==n-1 && arr[i]>arr[i-1])
        //     {
        //         return i;
        //     }
            
            
        //     if (i > 0 && i < n - 1 &&
        //         arr[i] > arr[i - 1] &&
        //         arr[i] > arr[i + 1])
        //         return i;
        // }
        // return 0;


           int low = 0;
        int high = arr.length - 1;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] < arr[mid + 1]) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}