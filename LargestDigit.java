
public class LargestDigit {
    public static void main(String[] args) {

        int n = 58321;
        int max = 0;

        do {
            int digit = n % 10;

            if (digit > max) {
                max = digit;
            }

            n = n / 10;

        } while (n > 0);

        System.out.println("Largest Digit = " + max);
    }
}
