import java.util.Scanner;

public class Following_Directions_1791B {
    public static String getDirection(String s,int n){
        int x=0,y=0;
        char ch;
        for(int i=0;i<n;i++){
            ch=s.charAt(i);
            if(ch=='U')
                x=x+1;
            else if(ch=='D')
                x=x-1;
            else if(ch=='L')
                y=y-1;
            else if(ch=='R')
                y=y+1;
            if(x==1&&y==1)
                return "Yes";
        }

  return "No";  }
    public static void main(String[] args){
        Scanner sc=new Scanner (System.in);
        int t=sc.nextInt();
        for(int i=0;i<t;i++){
            int n=sc.nextInt();
            String s=sc.next();
           System.out.println(getDirection(s,n));
        }
    }
}
