class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        int j=1,i=1;

        for(i=1;i<n;i++){
            if (nums[i]!=nums[j-1]){
                nums[j]=nums[i];
                j++;
            }
        }
        return j;
    }
}