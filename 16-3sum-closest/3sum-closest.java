class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int n=nums.length;
        int s=Integer.MAX_VALUE;
        Arrays.sort(nums);
        for(int k=0;k<n-2;k++){
            if(k>0 && nums[k]==nums[k-1]) continue; //skip dups
            int i=k+1,j=n-1;
            while(i<j){
                int sum=nums[i]+nums[j]+nums[k];
                if(s == Integer.MAX_VALUE ||Math.abs(target-sum)<Math.abs(target-s))s=sum;
                if (sum == target)
                    return sum;

                else if (sum > target)
                    j--;

                else
                    i++;
            }
        }
        return s;
    }
}