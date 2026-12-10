class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> Map = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            Map.put(nums[i],i);
        }

        for(int i=0;i<operations.length;i++){
            int old = operations[i][0];
            int newVal = operations[i][1];

            int index = Map.get(old);

            nums[index] = newVal;

            Map.remove(old);
            Map.put(newVal,index);
        }

        return nums;
    }
}