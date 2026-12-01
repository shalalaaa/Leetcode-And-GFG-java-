import java.util.Scanner;
public class ZeroToFive {
    public static int convertFive(int n) {
        if (n == 0) {
            return 5;
        }

        int result = 0;
        int place = 1;

        while (n > 0) {
            int digit = n % 10;

            if (digit == 0) {
                digit = 5;
            }

            result = result + digit * place;
            place = place * 10;
            n = n / 10;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int answer = convertFive(n);

        System.out.println("Output: " + answer);

        sc.close();
    }
}