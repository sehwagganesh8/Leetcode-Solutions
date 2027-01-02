class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n=nums.length;
        Set<List<Integer>> unique = new HashSet<>();
        for(int i=0;i<n;i++){
            Set<Integer> seen =new HashSet<>();
            for(int j=i+1;j<n;j++){
                int third=-(nums[i]+nums[j]);
                if(seen.contains(third)){
                    List<Integer> temp = new ArrayList<>(Arrays.asList(nums[i],nums[j],(int)third));
                    Collections.sort(temp);
                    unique.add(temp);
                }
                seen.add(nums[j]);
            }
        }
        return new ArrayList<>(unique);
    }
}