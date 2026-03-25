import java.util.Scanner;

public class IQ_Test_25A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int lastEvenIndex = 0;
        int lastOddIndex = 0;
        int evenCount = 0;
        int oddCount = 0;
        for (int i = 1; i <= n; i++) {
            int num = sc.nextInt();

            if (num % 2 == 0) {
                evenCount++;
                lastEvenIndex = i;
            } else {
                oddCount++;
                lastOddIndex = i;
            }
        }
        if (evenCount == 1) {
            System.out.println(lastEvenIndex);
        } else {
            System.out.println(lastOddIndex);
        }
    }
}