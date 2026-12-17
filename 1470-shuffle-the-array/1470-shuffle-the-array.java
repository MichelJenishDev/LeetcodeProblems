class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] ans = new int[nums.length];
        int j=0;
        int suffle_index =0;
        for(int i=1;i<=n;i++){
             
             ans[suffle_index] = nums[j];
             ans[++suffle_index] = nums[j+n];
             j++;
             suffle_index++;
        }
        return ans;
    }
}