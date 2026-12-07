class Solution {
    public int maxArea(int[] nums) {
        int n=nums.length;
        int i=0,j=n-1;
        int marea=Integer.MIN_VALUE;
        while(i<j){
                int m=Math.min(nums[i],nums[j]);
                int area=m*(j-i);
                marea=Math.max(area,marea);
                if (nums[i] < nums[j]) {
                i++;
            } else {
                j--;
            }
        }
        return marea;
    }
}