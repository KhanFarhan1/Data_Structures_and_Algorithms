class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer , Integer> freq = new HashMap<>();
        for(int i = 0 ;i<nums.length;i++){
            if(freq.size() == 0){
                freq.put(nums[i] , i);
                continue;
            }
            int diff = target - nums[i];
            if(freq.getOrDefault(diff , -1) != -1){
                return new int[]{i , freq.get(diff)};
            }
            freq.put(nums[i] , i);
        }
        return new int[]{};
    }
}