
import java.util.*;

public class Array_product_ExceptItself {

    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 4};

        int n = nums.length;
        int[] answer = new int[n];

        int prefix = 1;

        // Calculate prefix product
        for (int i = 0; i < n; i++) {
            answer[i] = prefix;
            prefix = prefix * nums[i];
        }

        int suffix = 1;

        // Calculate suffix product
        for (int i = n - 1; i >= 0; i--) {
            answer[i] = answer[i] * suffix;
            suffix = suffix * nums[i];
        }

        // Print the answer array
        System.out.println(Arrays.toString(answer));
    }
}
