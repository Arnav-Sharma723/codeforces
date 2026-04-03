import java.util.Scanner;

public class Arpa_hard_exam_and_Mehrdad_naive_cheat_742A {
    public static void main(String args[]){
      Scanner sc=new Scanner(System.in);
      long n=sc.nextLong();
        int lg=0;
      if (n==0){
         System.out.println(1);
         return;
      }
      long rem=n%4;
      if (rem==1)
      {lg=8;}
      else if (rem==2)
      {lg=4;}
      else if (rem==3)
      {lg=2;}
        else {lg=6;}
System.out.println(lg);
    }
}
