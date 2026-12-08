
public class ProductDigits {
    public static void main(String[] args) {

        int n = 1234;
        int product = 1;

        do {
            int digit = n % 10;

            product = product * digit;

            n = n / 10;

        } while (n > 0);

        System.out.println("Product = " + product);
    }
}
