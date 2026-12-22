class Solution {
    public int findDuplicate(int[] nums) {
        // Arrays.sort(nums);
        // int i=0,n=nums.length;
        // for(int j=1;j<n;j++){
        //     if(nums[i]==nums[j])return nums[i];
        //     i=j;
        // }
        // return nums[i];
        // HashSet<Integer> set=new HashSet<>();
        // for(int i:nums){
        //     if(set.contains(i))return i;
        //     set.add(i);
        // }
        // return 0;
        boolean[] seen = new boolean[nums.length];
        for (int num : nums) {
            if (seen[num]) {
                return num;
            }
            seen[num] = true;
        }
        return -1;
    }
}