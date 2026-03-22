import java.util.Scanner;

public class Soldier_and_Banana_546A {
    public static long borrowedMoney(long k,long n,long w){
        long totalAmount=(k*w*(w+1))/2;
        long BorrowedMoney=totalAmount-n;
        if(BorrowedMoney<=0)
            return 0;
        return BorrowedMoney;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long k=sc.nextLong();
        long n=sc.nextLong();
        long w=sc.nextLong();
        System.out.println(borrowedMoney(k,n,w));
    }
}
