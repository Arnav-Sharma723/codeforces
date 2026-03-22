import java.util.Scanner;

public class Theatre_Square_1A {
    public static long countFlagstones(long n,long m,long a){
        long lengthStones=(n+a-1)/a;
        long widthStones=(m+a-1)/a;
        return(lengthStones*widthStones);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        long m=sc.nextLong();
        long a=sc.nextLong();
        System.out.println(countFlagstones(n,m,a));
 sc.close();   }
}
