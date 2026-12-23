//import java.util.*;
public class Find_Duplicate {
    public static void main(String[] args) {

        int[] nums = {1, 3, 4, 2, 2};

        int slow = nums[0];
        int fast = nums[0];

        // Step 1: Find the intersection point
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];

        } while (slow != fast);

        // Step 2: Find the entrance of the cycle
        slow = nums[0];

        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        System.out.println("Duplicate number: " + slow);
    }
}
