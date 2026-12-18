class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        
        for(int num:nums) set.add(num);

        int longest = 0;

        for(int num : set){
            if(set.contains(num - 1)) continue;

            int current = 1;
            int next = num + 1;

            while(set.contains(next)){
                current += 1;
                next++;
            }
            longest = Math.max(longest, current);
        }

        return longest;


    }
}