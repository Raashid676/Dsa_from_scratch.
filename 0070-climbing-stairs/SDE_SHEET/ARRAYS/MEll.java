
public class MEll {

    
    // Returns the majority element.
    public int majorityElement(int[] nums) {
        int candidate = 0;
        int balance = 0;

        // Cancel different values while preserving the strict majority.
        for (int value : nums) {
            // A zero balance starts a new candidate group.
            if (balance == 0) {
                candidate = value;
            }

            // Matching values add support; different values cancel support.
            if (value == candidate) {
                balance++;
            } else {
                balance--;
            }
        }

        return candidate;
    }
}

// Driver code
class Main {
    public static void main(String[] args) {
        int[] nums = {2, 3, 2, 3, 3, 1, 3, 3};

        // instance for class Solution
        MEll sol = new MEll();

        System.out.println(sol.majorityElement(nums));
    }
}
    

