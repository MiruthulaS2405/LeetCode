class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;

        int result = n*(n+1)/2;

        int normal = 0;
        for(int num:nums){
            normal+=num;
        }
        return result-normal;
    }
}