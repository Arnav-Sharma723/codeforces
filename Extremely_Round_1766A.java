import java.util.Scanner;

public class Extremely_Round_1766A {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            int x=0;
            if(n<=9)
                x=n/1;
            else if(n<=99)
                x=9+n/10;
            else if(n<=999)
                x=18+n/100;
           else if(n<=9999)
                x=27+n/1000;
            else if(n<=99999)
                x=36+n/10000;
            else if(n<=999999)
                x=45+n/100000;
            System.out.println(x);
        }
    }
}
