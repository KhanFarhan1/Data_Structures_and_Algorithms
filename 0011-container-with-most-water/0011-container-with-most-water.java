class Solution {
    public int maxArea(int[] nums) {
        int left = 0 ; int right = nums.length-1;
        int ans = Integer.MIN_VALUE;
        int currarea = 0;
        while(left<right){
            currarea = Math.min(nums[left] , nums[right]) * (right-left);
            ans = Math.max(ans , currarea);
            if(nums[left] < nums[right]){
                left++;
            }else{
                right--;
            }
        }
        return ans;
    }
}