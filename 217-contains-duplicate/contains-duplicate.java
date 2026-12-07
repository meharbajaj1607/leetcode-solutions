class Solution {
    public boolean containsDuplicate(int[] nums) {
        // HashSet<Integer> set = new HashSet<>();
        // for(int x:nums){
        //     if(set.contains(x)) return true;
        //     set.add(x);
        // }
        // return false;
        Arrays.sort(nums);
        int n=nums.length;
        int i=0,j=1;
        while(j<n){
            if(nums[i]==nums[j])return true;
            else i=j;
            j++;
        }
        return false;
    }
}