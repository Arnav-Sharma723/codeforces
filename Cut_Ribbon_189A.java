import java.util.Scanner;

public class Cut_Ribbon_189A {
    public static int ribbon(int n,int a,int b,int c){
        int numberOfRibbons=0;
       for(int i=0;i<=n/a;i++){
           for(int j=0;j<=(n-i*a)/b;j++){
               int remaining=n-(i*a+j*b);
               if(remaining>=0&&remaining%c==0){
                   int k=remaining/c;
                   numberOfRibbons=Math.max(numberOfRibbons,i+j+k);
               }
            }
        }
   return numberOfRibbons; }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        System.out.println(ribbon(n,a,b,c));
    }
}
