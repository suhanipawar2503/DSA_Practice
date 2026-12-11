class Solution {
    public void moveZeroes(int[] arr) {
        int n=arr.length;
        int i=0;
        
        while(i<n)
        {
            if(arr[i]==0)
            {
              
                break;
            }
            i++;
        }
        int j=i+1;
      
        while(i<n && j<n)
        {
            if(arr[j]!=0)
            {
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
            }
            j++;
        }

    }
}



































