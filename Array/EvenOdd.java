public class EvenOdd {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6};

        int even = 0;
        int odd = 0;

        // Traverse array using for-each loop
        for (int num : arr) {

            if (num % 2 == 0) {
                even++;
            } 
            else {
                odd++;
            }
        }

        // Store counts in an array
        int[] result = {even, odd};

        System.out.println("Even numbers: " + result[0]);
        System.out.println("Odd numbers: " + result[1]);
    }
}
