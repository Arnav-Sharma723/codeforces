import java.util.Scanner;

public class T_primes_230B {
    public static String checkDivisor(long n) {
        long divi = 1;
        for (long i = 1; i <= n / 2; i++) {
            if (n % i == 0)
                divi++;
        }
        if (divi == 3) return "YES";
        else return "NO";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        for (int i = 1; i <= n; i++) {
            long number=sc.nextLong();
            System.out.println(checkDivisor(number));
        }
    }
}