class Solution {
    public int missingNumber(int[] nums) {
        int sum=0;
        int n=nums.length+1;
        int tar=n*(n-1)/2;
        for(int i=0;i<n-1;i++)
        {
            sum+=nums[i];
        }
        int k=tar-sum;
        return k;
    }
}