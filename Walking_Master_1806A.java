import java.util.Scanner;

public class Walking_Master_1806A {
    public static int walking(int a,int b,int c,int d){
        if(d<b)
            return -1;
        int reachedX=a+(d-b);
        if(c>reachedX)
            return -1;
        return (d-b)+(reachedX-c);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0;i<t;i++)
            {
            int a=sc.nextInt();
            int b=sc.nextInt();
            int c=sc.nextInt();
            int d=sc.nextInt();
            System.out.println(walking(a,b,c,d));
            }
    }
}
