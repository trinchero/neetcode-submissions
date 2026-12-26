class Solution {
    public int missingNumber(int[] nums) {
        int sumTotal=0;
        int sumExpected=nums.length;
        for(int i=0;i<nums.length;i++){
            sumExpected+=i;
            sumTotal+=nums[i];
        }
        return sumExpected-sumTotal;
    }
}
