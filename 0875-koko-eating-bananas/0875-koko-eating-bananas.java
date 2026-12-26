
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int maxNum = 0;

        for (int i = 0; i < piles.length; i++) {
            maxNum = Math.max(maxNum, piles[i]);
        }

        int left = 1;
        int right = maxNum;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            long hours = CalHours(piles, mid);

            if (hours <= h) {
                right = mid - 1;
            }
            else {
                left = mid + 1;
            }
        }

        return left;
    }

    public long CalHours(int[] piles, int hr) {

        long totalHr = 0;

        for (int i = 0; i < piles.length; i++) {

            totalHr += (piles[i] + (long) hr - 1) / hr;
        }

        return totalHr;
    }
}
