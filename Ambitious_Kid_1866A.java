import java.util.Scanner;

public class Ambitious_Kid_1866A {
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int N=sc.nextInt();
    int min=Integer.MAX_VALUE;
   for(int i=0;i<N;i++){
       int a=sc.nextInt();
       a=Math.abs(a);
       min=Math.min(a,min);
   }
   System.out.print(min);
}}
