//==============================OPTIIMIZED================================================
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        System.out.println(Arrays.toString(nums));
        List<List<Integer>> result = new ArrayList<>();
        // for (int k = 0; k < n - 2; k++) {

        //     // Skip duplicate first elements
        //     if (k > 0 && nums[k] == nums[k - 1])
        //         continue;

        //     // No possible triplet if first element is positive
        //     if (nums[k] > 0)
        //         break;

        //     int i = k + 1;
        //     int j = n - 1;

        //     while (i < j) {

        //         int sum = nums[k] + nums[i] + nums[j];

        //         if (sum == 0) {

        //             result.add(Arrays.asList(nums[k], nums[i], nums[j]));

        //             i++;
        //             j--;

        //             // Skip duplicate second elements
        //             while (i < j && nums[i] == nums[i - 1])
        //                 i++;

        //             // Skip duplicate third elements
        //             while (i < j && nums[j] == nums[j + 1])
        //                 j--;

        //         } 
        //         else if (sum < 0) {
        //             i++;
        //         } 
        //         else {
        //             j--;
        //         }
        //     }
        // }
        for(int k=0;k<n-2;k++){
            if (k > 0 && nums[k] == nums[k - 1]) continue;
            if(nums[k]>0)break;
            int i=k+1,j=n-1;
            while(i<j){
                int sum=nums[i]+nums[j]+nums[k];
                if(sum==0){ 
                    result.add(Arrays.asList(nums[k], nums[i], nums[j]));
                    i++;j--;
                    while(i<j && nums[i]==nums[i-1]) i++;
                    while(i<j && nums[j]==nums[j+1]) j--;
                }
                else if(sum<0) i++;
                else j--;
            }
        }
        return result;
    }
}