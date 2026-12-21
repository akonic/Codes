class Solution {
    public long subArrayRanges(int[] nums) {
        long ans=0;
        int n = nums.length;
        for(int i=0;i<n;i++)
        {
            int a= nums[i];
            int b= nums[i];
            for(int j=i;j<n;j++)
            {
                if(nums[j]<a)
                {
                    a=nums[j];
                }
                if(nums[j]>b)
                {
                    b=nums[j];
                }
                ans+=(long)(b-a);
            }
        }
        return ans;

    }
}