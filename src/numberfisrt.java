import java.util.Scanner;

public class numberfisrt {
    public static void main(String[] args) {
        int count = 0;
        int n = 2;


        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your prime : ");
        int number = scanner.nextInt();

        while (count < number) {
            boolean check = true;

            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    check = false;
                    break;
                }
            }
            if (check) {
                System.out.println("Number prime is :" + n);
                count++;
            }
            n++;
        }
    }

}
