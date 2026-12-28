class Solution {
    public int absDifference(int[] nums, int k) {
        int maxSum=0;
        int minSum=0;
        Arrays.sort(nums);
        int i=0;
        int j=nums.length-1;
        while(i<k){
           maxSum+=nums[i];
           minSum+=nums[j];
           j--;
           i++; 
        }
        return Math.abs(maxSum-minSum);
    }
}