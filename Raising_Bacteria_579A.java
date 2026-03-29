import java.util.Scanner;

public class Raising_Bacteria_579A{
    public static int countBacteria(int n){
        int bacteria=0;
      while(n>0){
          if((n&1)==1)
              bacteria++;
          n>>=1;
      }
 return bacteria;   }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(countBacteria(n));
    }
}