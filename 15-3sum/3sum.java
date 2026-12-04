// class Solution {
//     public List<List<Integer>> threeSum(int[] nums) {
//         HashSet<ArrayList<Integer>> set=new HashSet<>();
//         Arrays.sort(nums);
//         int n=nums.length;
//         System.out.println(Arrays.toString(nums));
//         for(int k=0;k<n-2;k++){
//             int i=k+1,j=n-1;
            
//             while(i<j){
//                 if(nums[i]+nums[j]==nums[k]*-1){
//                         ArrayList<Integer> list = new ArrayList<>();
//                         list.add(nums[i]);
//                         list.add(nums[k]);
//                         list.add(nums[j]);
//                         //Collections.sort(list);
//                         set.add(list);
//                         i++;
//                         j--;
//                         //break;
//                     }else if(nums[i]+nums[j]<nums[k]*-1) i++;
//                     else j--;
//             }
//         }
//         List<List<Integer>> l = new ArrayList<>(set);
//         return l;
//     }
// }



//================================OPTIIMIZED==================================================
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);
        int n = nums.length;

        for (int k = 0; k < n - 2; k++) {

            // Skip duplicate first elements
            if (k > 0 && nums[k] == nums[k - 1])
                continue;

            // No possible triplet if first element is positive
            if (nums[k] > 0)
                break;

            int i = k + 1;
            int j = n - 1;

            while (i < j) {

                int sum = nums[k] + nums[i] + nums[j];

                if (sum == 0) {

                    result.add(Arrays.asList(nums[k], nums[i], nums[j]));

                    i++;
                    j--;

                    // Skip duplicate second elements
                    while (i < j && nums[i] == nums[i - 1])
                        i++;

                    // Skip duplicate third elements
                    while (i < j && nums[j] == nums[j + 1])
                        j--;

                } 
                else if (sum < 0) {
                    i++;
                } 
                else {
                    j--;
                }
            }
        }

        return result;
    }
}