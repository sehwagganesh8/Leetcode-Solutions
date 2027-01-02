class Solution {
    public void nextPermutation(int[] nums) {
        int n=nums.length;
        if(n<=1) return;
        int breakpoint=-1;
        for(int i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                breakpoint=i;
                break;
            }
        }
        if(breakpoint==-1){
            rev(0,n-1,nums);
            return;
        }
        for(int i=n-1;i>=breakpoint;i--){
            if(nums[i]<=nums[breakpoint]) continue;
            int temp=nums[i];
            nums[i]=nums[breakpoint];
            nums[breakpoint]=temp;
            break;
        }
        rev(breakpoint+1,n-1,nums);
    }
    public void rev(int left,int right,int[] nums){
        while(left<right){
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++; right--;
        }
    }
}