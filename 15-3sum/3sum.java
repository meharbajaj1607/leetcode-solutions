// class Solution {
//     public List<List<Integer>> threeSum(int[] nums) {
//         HashSet<ArrayList<Integer>> set=new HashSet<>();
//         Arrays.sort(nums);
//         int n=nums.length;
//         System.out.println(Arrays.toString(nums));
//         for(int k=0;k<n;k++){
//             int i=0,j=n-1;
//             ArrayList<Integer> list = new ArrayList<>();
//             while(i<j){
//                 if(i==k) i++;
//                 else if(j==k)j--;
//                 else{
//                     if(nums[i]+nums[j]==nums[k]*-1){
//                         list.add(nums[i]);
//                         list.add(nums[k]);
//                         list.add(nums[j]);
//                         Collections.sort(list);
//                         set.add(list);
//                         i++;
//                         j--;
//                         break;
//                     }else if(nums[i]+nums[j]<nums[k]*-1) i++;
//                     else j--;
//                 }
//             }
//         }
//         List<List<Integer>> l = new ArrayList<>(set);
//         return l;
//     }
// }
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        HashSet<ArrayList<Integer>> set = new HashSet<>();

        Arrays.sort(nums);
        int n = nums.length;

        for (int k = 0; k < n - 2; k++) {

            int i = k + 1;
            int j = n - 1;

            while (i < j) {

                int sum = nums[k] + nums[i] + nums[j];

                if (sum == 0) {

                    ArrayList<Integer> list = new ArrayList<>();

                    list.add(nums[k]);
                    list.add(nums[i]);
                    list.add(nums[j]);

                    set.add(list);

                    i++;
                    j--;

                } else if (sum < 0) {
                    i++;
                } else {
                    j--;
                }
            }
        }

        return new ArrayList<>(set);
    }
}