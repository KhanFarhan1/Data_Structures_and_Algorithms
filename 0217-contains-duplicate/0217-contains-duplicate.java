class Solution {
    public boolean containsDuplicate(int[] nums) {
        if(nums.length == 1){
            return false;
        }
        HashMap<Integer , Integer> freq = new HashMap<>();
        for(int i = 0 ; i<nums.length ; i++){
            if(freq.size() == 0){
                freq.put(nums[i] , 1);
                continue;
            }
            if(freq.containsKey(nums[i])){
                return true;
            }
            freq.put(nums[i] , 1);
        }
        return false;
    }
}