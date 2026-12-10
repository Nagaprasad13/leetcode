class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int[] ans=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int find=operations[i][0],replace=operations[i][1];
            int idx=map.get(find);
            map.remove(find);
            map.put(replace,idx);
        }
        for(int key:map.keySet()){
            ans[map.get(key)]=key;
        }
        return ans;
    }
}