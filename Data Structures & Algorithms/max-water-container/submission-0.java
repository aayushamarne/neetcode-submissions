class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length-1;
        int maxi = 0;
        for(int i=0;i<height.length;i++){
            int width = right - left;
            int h = Math.min(height[left],height[right]);
            int area = width * h;
            maxi = Math.max(maxi,area);
            if(height[left] < height[right]){
                left++;
            }else{
                right--;
            }

        }
        return maxi;
    }
}
