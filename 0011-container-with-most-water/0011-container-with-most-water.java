class Solution {
    public int maxArea(int[] height) {

        int left=0;
        int right=height.length-1;
        int max_Area=0;
        while(left<right)
        {
            int width=right-left;
            int height1 = Math.min(height[left],height[right]);
            max_Area = Math.max(max_Area , width * height1);

            if(height[left]<=height[right])
            {
                left++;
            }
            else
            {
                right--;
            }
        }

       return max_Area;
        
    }
}

//  int maxArea=0;

//         for(int i=0;i<height.length;i++)
//         {
//             for(int j=i+1;j<height.length;j++)
//             {
//                 int width = (j-i);
//                 int height1 = Math.min(height[i],height[j]);
//                 maxArea = Math.max ( width*height1 , maxArea);
//             }
//         }
//         return maxArea;