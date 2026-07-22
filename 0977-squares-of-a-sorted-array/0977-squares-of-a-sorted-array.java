class Solution {
    public int[] sortedSquares(int[] nums) {

        int[] res = new int[nums.length];
        int resIdx = nums.length-1;

        int l=0;
        int r=nums.length-1;
        while(l<=r)
        {
            if(Math.abs(nums[l]) > Math.abs(nums[r]) )
            {
                res[resIdx] = nums[l]*nums[l];
                l++;
            }else
            {
                 res[resIdx] = nums[r]*nums[r];
                 r--;
            }
            resIdx--;
        }

        return res;
        
    }
}