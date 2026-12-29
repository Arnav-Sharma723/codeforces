import java.util.Scanner;

public class Vasilijie_in_Cacak_1878C {
    public static void main(String aargs[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            long n=sc.nextLong();
            long k=sc.nextLong();
            long x=sc.nextLong();
            long ss=(k*(k+1))/2;
            long ls=(k*(n-k+1+n))/2;
            if (x<=ls&&x>=ss)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
    }
}
