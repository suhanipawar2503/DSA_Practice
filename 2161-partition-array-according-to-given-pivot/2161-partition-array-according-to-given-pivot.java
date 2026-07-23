class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        
        int n = nums.length;
        int less=0;
        int equal=0;
        int greater=0;

        for(int x : nums) {
            if (x==pivot) equal++;
            else if(x>pivot) greater++;
        }

        equal = n- (equal+greater);
        greater = n - greater;

        int[] ans = new int[n];
        for(int x : nums)
        {
            if(x < pivot) ans[less++] = x;
            else if(x==pivot) ans[equal++] =x;
            else ans[greater++] = x;
        }

        return ans;
    }
}