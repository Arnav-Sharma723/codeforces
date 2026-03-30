import java.util.Scanner;

public class Oleysa_And_Rodion_584A {
  public static void main (String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int t=sc.nextInt();
      if(n==1&&t==10){
          System.out.println("-1");
      }
      else{
          if(t==10){
              System.out.print("10");
              for(int i=1;i<=n-2;i++){
                  System.out.print("0");
              }
          }
          else{
              System.out.print(t);
              for(int i=1;i<=n-1;i++){
                  System.out.print("0");
              }
          }
      }
  }
}
