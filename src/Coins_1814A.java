import java.util.Scanner;

public class Coins_1814A {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0;i<t;i++){
            long n=sc.nextLong();
            long k=sc.nextLong();
            if(n%2==0)
                System.out.println("Yes");
            else if (k%2!=0&&n%2!=0)
                System.out.println("Yes");
            else
                System.out.println("No");

        }
    }
}