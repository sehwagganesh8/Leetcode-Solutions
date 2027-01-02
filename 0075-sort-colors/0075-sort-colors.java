class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        int mid = 0, low = 0, high = n - 1;
        while (mid <= high) {
            if (nums[mid] == 1) {
                mid++;
            } else if (nums[mid] == 0) {
                swapele(low, mid, nums);
                low++;
                mid++;
            } else {
                swapele(high, mid, nums);
                high--;
            }
        }
    }

    public void swapele(int X, int Y, int[] nums) {
        int temp = nums[X];
        nums[X] = nums[Y];
        nums[Y] = temp;
    }
}