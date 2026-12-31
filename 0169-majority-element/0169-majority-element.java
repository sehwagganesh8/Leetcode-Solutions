class Solution {
    public int majorityElement(int[] nums) {
        // int n = nums.length;
        // Map<Integer, Integer> mpp = new HashMap<>();
        // for (Integer word : nums) {
        //     mpp.put(word, mpp.getOrDefault(word, 0) + 1);
        // }
        // int maxValue = Integer.MIN_VALUE;
        // int maxKey=0;
        // for (Map.Entry<Integer, Integer> entry : mpp.entrySet()) {
        //     if (entry.getValue() > maxValue) {
        //         maxValue = entry.getValue();
        //         maxKey = entry.getKey();
        //     }
        // }
        // if(maxValue>n/2){
        //     return maxKey;
        // }

        int candidate=0,cnt=0;
        for(int value:nums){
            if(cnt==0){
                candidate=value;
            }
            if(value==candidate){
                cnt++;
            }
            else cnt--;
        }
        return candidate;
    }
}