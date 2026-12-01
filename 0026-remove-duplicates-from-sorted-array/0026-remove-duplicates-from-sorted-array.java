class Solution {
    public int removeDuplicates(int[] nums) {
        int k =0;
        int test = nums[0];
        nums[k++] = nums[0];
        for(int i=0;i<nums.length;i++){
             if(test!=nums[i]){
                 nums[k++] = nums[i];
                 test = nums[i];
             }
        }
        return k;
    }
}