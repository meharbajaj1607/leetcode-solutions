class Solution {
    public int[] twoSum(int[] nums, int target) {
        // HashMap<Integer,Integer> map = new HashMap<>();
        // int[] list = new int[2];
        // for(int i=0;i<numbers.length;i++){
        //     int c = target - numbers[i];
        //     if(map.containsKey(c)){
        //         list[0] = i+1;list[1] = map.get(c)+1;
        //         Arrays.sort(list);
        //         return list;
        //     }
        //     map.put(numbers[i],i);
        // }
        // return list;
        int i=0,j=nums.length-1;
        int[] list = new int[2];
        while(i<j){
            int sum=nums[i]+nums[j];
            if(sum==target) {
                list[0]=i+1;
                list[1]=j+1;
                return list;
            }
            else if(sum<target) i++;
            else j--;
        }
        return list;
    }
}