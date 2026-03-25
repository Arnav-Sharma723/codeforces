import java.util.Scanner;

public class Lucky_1676A {
    public static String checkLucky(int  ticket){
        int firsthalf=0,secondhalf=0;
        for(int i=1;i<=3;i++){
             secondhalf+=ticket%10;;
             ticket/=10;
        }
        for (int i=0;i<3;i++){
            firsthalf+=ticket%10;
            ticket/=10;
        }
        if(firsthalf==secondhalf)
            return "YES";
        else
            return "NO";
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1;i<=n;i++){
            int ticket=sc.nextInt();
            System.out.println(checkLucky(ticket));
        }
    }
}
