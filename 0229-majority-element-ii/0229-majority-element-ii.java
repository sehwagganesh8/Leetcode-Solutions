
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        List<Integer> arr = new ArrayList<>();
        int candidate1 = 0, candidate2 = 0;
        int cnt1 = 0, cnt2 = 0;
        for (int i : nums) {
            if (i == candidate1) {
                cnt1++;
            } else if (i == candidate2) {
                cnt2++;
            } else if (cnt1 == 0) {
                candidate1 = i;
                cnt1++;
            } else if (cnt2 == 0) {
                candidate2 = i;
                cnt2++;
            } else {
                cnt1--;
                cnt2--;
            }
        }
        int verify1 = 0, verify2 = 0;
        for (int x : nums) {
            if (x == candidate1)
                verify1++;
            if (x == candidate2)
                verify2++;
        }
        int T = n / 3;
        if (verify1 > T)
            arr.add(candidate1);
        if (candidate1 != candidate2 && verify2 > T)
            arr.add(candidate2);
        return arr;
    }
}