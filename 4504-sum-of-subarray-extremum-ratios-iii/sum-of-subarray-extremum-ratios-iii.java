class Solution {
    public long extremumRatioSum(int[] nums) {
        long ans=1;
        long cnt=1;
        //in this 
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]==nums[i-1])
            {
                cnt++;
            }
            else{
                cnt=1;
            }
            ans+=cnt;
        }
        return ans;
    }
}