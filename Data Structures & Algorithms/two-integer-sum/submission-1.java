class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> hm= new HashMap<>();

        int[] result = new int[2];

        int n= nums.length;
        for(int i=0;i<n;i++){
            int diff=target-nums[i];
            if(hm.containsKey(diff)){
                result[0] = hm.get(diff);
                result[1] =i;
                return result;
            }
            hm.put(nums[i],i);
            
        }
        return result;
    }
}
