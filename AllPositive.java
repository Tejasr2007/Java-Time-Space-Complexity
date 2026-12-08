
public class AllPositive {
    public static void main(String[] args) {

        int a[] = {10, 20, 30, 40, 50};

        int flag = 1;

        for (int i = 0; i < a.length; i++) {

            if (a[i] <= 0) {
                flag = 0;
                break;
            }
        }

        if (flag == 1) {
            System.out.println("All elements are positive");
        }
        else {
            System.out.println("All elements are not positive");
        }
    }
}
