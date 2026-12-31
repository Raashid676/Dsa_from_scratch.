package TwoPointers;

public class permutations {
    
    public void reverse(int [] nums, int left , int right){
        while(left < right){

            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
    public void nextPermutation(int[] nums) {
        int n = nums.length;

        if(n <= 1){
            return;
        }

        int pivot = n-2;
        while(pivot >= 0 && nums[pivot] >= nums[pivot + 1]){
            pivot--;
        }

        if(pivot < 0){
            reverse(nums, 0 , n-1);
            return;
        }

        int suc = n - 1;

        while(nums[suc] <= nums[pivot]){
            suc--;
        }

        int temp = nums[pivot];
        nums[pivot] = nums[suc];
        nums[suc] = temp;

        reverse(nums, pivot+1, n-1);
        
    }
}
    

