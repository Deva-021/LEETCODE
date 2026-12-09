class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l=0,r=0,sum=0,least=nums.length+1;
        while(r<nums.length){
            sum=sum+nums[r];
            while(sum>=target){
                if(sum>=target){
                    least=Math.min(least,r-l+1);
                }
                sum=sum-nums[l];
                l++;
            }
            r++;
        }
        if(least==nums.length+1){
            return 0;
        }
        return least;
    }
}