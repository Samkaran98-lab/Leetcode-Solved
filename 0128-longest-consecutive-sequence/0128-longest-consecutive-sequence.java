class Solution {
    public int longestConsecutive(int[] nums) {
        int currCount = 0;
        int maxCount = 0;

        HashSet<Integer> set = new HashSet<>();
        for(int num:nums){
           set.add(num);
        }

        for(int val:set){
            if(!set.contains(val-1)){
                int x = val;
                currCount = 1;

                while(set.contains(x+1)){
                    currCount ++;
                    x++;
                }
                maxCount = Math.max(maxCount,currCount);
            }
        }
    return maxCount;
    }
}