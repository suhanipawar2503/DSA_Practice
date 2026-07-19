class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int [] ans = new int[n];

        int l=0 , r=n-1;
        int ansIdx =n-1;

        while(l<=r)
        {
            if(Math.abs(nums[l]) > Math.abs(nums[r]))
            {
                ans[ansIdx]=nums[l]*nums[l];

                l++;
            }
            else
            {
                ans[ansIdx]=nums[r] * nums[r];
                
                r--;
            }
            ansIdx--;
        }

        return ans;
        
    }
}