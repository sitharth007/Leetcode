class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        int n = nums.length;
        int i = 0;
        while(i < n){
            int temp = i;
            int left = i;
            while(temp < n-1 && (long)nums[temp] + 1 == nums[temp+1]){
                temp++;
            }
            if (left == temp) {
                result.add(String.valueOf(nums[left]));
            } else {
                result.add(nums[left] + "->" + nums[temp]);
            }
            i = temp + 1;
        }
        return result;
    }
}