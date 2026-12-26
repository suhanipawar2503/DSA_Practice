class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        
        int maxNum=nums[0];

        for(int i=1;i<nums.length;i++){
            maxNum=Math.max(maxNum, nums[i]);
        }
        int left=1;
        int right=maxNum;

        while(left<=right)
        {
            int mid=left+(right-left)/2;

            long sum = calSum(nums, mid);
            if(sum<=threshold){
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return left;


    }

    public long calSum(int[] nums, int mid){
        long total=0;
        for(int i=0;i<nums.length;i++){

            total+=(nums[i]+mid-1)/mid;
        }
        return total;
    }
}