// class Solution {
//     public int removeDuplicates(int[] nums) {
//         if (nums.length == 0) {
//             return 0;
//         }
//         int count=0;
//         HashSet<Integer>set = new HashSet<>();
//         for(int i=0;i<nums.length;i++){
//             if(!set.contains(nums[i])){
//                 set.add(nums[i]);
//                 count++;
//             }
//             else nums[i] = Integer.MAX_VALUE;
//         }
//         Arrays.sort(nums);
//         return count;
//     }
// }

//optimised
class Solution {
    public int removeDuplicates(int[] nums) {
        
        int n=nums.length;
        int i=0;
        int j=1;

        // while(j<n){

        //     if(nums[i] != nums[j]){
        //         i++;
        //         nums[i]=nums[j];
        //     }

        //     j++;
        // }

        // return i+1;
        while(j<n){
            if(nums[i]==nums[j]) j++;
            else {
                int t=nums[i+1];
                nums[i+1]=nums[j];
                nums[j]=t;
                j++;
                i++;
            }
        }
        System.out.println(i+" "+j);
        return i+1;
    }
}