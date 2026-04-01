import java.util.Scanner;

public class Expression_479A {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    int b=sc.nextInt();
    int c=sc.nextInt();
    int ans=0;
    ans=a+b+c;
        ans=Math.max(ans,a*b*c);
        ans=Math.max(ans,(a+b)*c);
        ans=Math.max(ans,a*(b+c));
        ans=Math.max(ans,a+b*c);
        System.out.println(ans);
}}
