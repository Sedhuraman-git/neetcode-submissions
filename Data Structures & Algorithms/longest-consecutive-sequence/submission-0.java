class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        if(nums.length == 0) return 0;
        int longest = 0;
        int count = 0;
        int lastsmallest = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] - 1 == lastsmallest){
                count++;
                lastsmallest = nums[i];
            }else if(lastsmallest != nums[i]){
                count = 1;
                lastsmallest = nums[i];
            }
            longest = Math.max(longest , count);
        }
        return longest;
    }
}
