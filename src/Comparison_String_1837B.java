import java.util.Scanner;
import java.util.Stack;

public class Comparison_String_1837B {
    public static int check(String s){
        int cost=1;
        int maxLength=1;
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)==s.charAt(i-1)){
               cost++;
            }
            else {
                cost=1;
            }
             maxLength=Math.max(cost,maxLength);
        }
    return maxLength+1;
    }


    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        while(t-->0){
            int n=in.nextInt();
            String s=in.next();
            System.out.println(check(s));
        }
    }
}
