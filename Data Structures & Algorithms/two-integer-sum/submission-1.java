class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap <Integer, Integer> map=new HashMap<>();
        int i=0;
        int s=0;
        for(int k=0;k<nums.length;k++){
            map.put(nums[k], k);
        }
        for(i=0;i<nums.length;i++){
            s=target-nums[i];
            if(map.containsKey(s) && map.get(s)!=i){
                break;
            }
        }
        return new int[]{i, map.get(s)}; 

    }
}