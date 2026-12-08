
public class ReverseNumber {
    public static void main(String[] args) {

        int n = 1234;
        int reverse = 0;

        do {
            int digit = n % 10;

            reverse = reverse * 10 + digit;

            n = n / 10;

        } while (n > 0);

        System.out.println("Reverse = " + reverse);
    }
}
