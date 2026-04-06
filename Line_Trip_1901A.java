import java.util.Scanner;

public class Line_Trip_1901A {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0;i<t;i++){
        int n=sc.nextInt();
        int x=sc.nextInt();
        int s=0,l=0,g=0;
        for(int j=0;j<n;j++){
            int m=sc.nextInt();
           g=m-l;
           l=m;
           s=Math.max(s,g);
        }
        s=Math.max(s,2*(x-l));
        System.out.println(s);
    }}
}
