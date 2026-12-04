class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);//for remainder 0 
        int prefix=0;
        for(int i=0;i<nums.length;i++){
            prefix+=nums[i];
            int remainder=prefix%k;
            if(map.containsKey(remainder)){
                if(i-map.get(remainder)>=2){//finding subarray length when we find another same remainder,and identify its length
                    return true;
                }
            }
            else{
                map.put(remainder,i);
            }
        }
        
        
        return false;
    }
}