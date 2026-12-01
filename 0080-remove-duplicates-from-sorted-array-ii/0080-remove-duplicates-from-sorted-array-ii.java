class Solution {
    public int removeDuplicates(int[] nums) {
        int k =0;
        int test = nums[0];
        nums[k++] = nums[0];
        int count =1;
        for(int i=1;i<nums.length;i++){
            if(test!=nums[i]){
                 nums[k++] = nums[i];
                 test = nums[i];
                 count = 1;
            }
            else if(test == nums[i] && count<2){
                 nums[k++] = nums[i];
                 count++;
            }
            
        }
        return k;
    }
}