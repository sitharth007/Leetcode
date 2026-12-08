class Solution {
    public int minimumAverageDifference(int[] nums) {
        int res = 0;
        long m_avg = Integer.MAX_VALUE;
        int n = nums.length;
        
        long totalsum = 0;
        for(int num:nums){
            totalsum += num;
        }

        long prefixsum = 0;
        for(int i = 0; i < n; i++){
            prefixsum += nums[i];
            
            long suffixsum = totalsum - prefixsum;
            
            long s_avg = prefixsum/(i+1);
            long e_avg = 0;
            if(i == n-1) e_avg = 0;
            else e_avg = (suffixsum)/(n-i-1);

            long avg = Math.abs(s_avg - e_avg);
            
            if(avg < m_avg){
                m_avg = avg;
                res = i;
            }

        }
        return res;
    }
}


