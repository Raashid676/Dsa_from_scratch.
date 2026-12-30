package TwoPointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class threesum {

    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        List<List<Integer>> answer = new ArrayList<>();


        if (n < 3) {
            return answer;
        }

        Arrays.sort(nums);

        for (int fixed = 0; fixed < n - 2; fixed++) {
          
            if (fixed > 0 && nums[fixed] == nums[fixed - 1]) {
                continue;
            }

            int left = fixed + 1;
            int right = n - 1;

            while (left < right) {
                long sum =
                    (long) nums[fixed] +
                    nums[left] +
                    nums[right];

          
                if (sum < 0) {
                    left++;

                }

                else if (sum > 0) {
                    right--;
                }
                else {
                    answer.add(Arrays.asList(
                        nums[fixed],
                        nums[left],
                        nums[right]
                    ));

                    left++;
                    right--;

                    while (left < right &&
                           nums[left] == nums[left - 1]) {
                        left++;
                    }

                    while (left < right &&
                           nums[right] == nums[right + 1]) {
                        right--;
                    }
                }
            }
        }

        return answer;
    }
}




    

