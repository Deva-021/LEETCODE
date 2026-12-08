class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long total=0;
        for(int i=0;i<n;i++){
            total+=nums[i];
        }
        long sum=0,min=Long.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            long avg1=sum/(i+1);
            long avg2;
            if(i==n-1){
                avg2=0;
            }
            else{
                avg2=(total-sum)/(n-i-1);
            }
            long diff=Math.abs(avg1-avg2);
            if(diff<min){
                min=diff;
                ans=i;
            }
        }
        return ans;
    }
}