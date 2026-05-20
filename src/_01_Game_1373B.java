import javax.swing.*;
import java.util.Scanner;

public class _01_Game_1373B {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0) {
            String s = sc.next();
            int zeros=0;
            int ones=0;
            for(int i=0;i<s.length();i++){
                if(s.charAt(i)=='0'){
                    zeros++;}
                    else
                        ones++;
                }
            int moves=Math.min(ones,zeros);
            if(moves%2==0)
                System.out.println("NET");
            else
                System.out.println("DA");
            }
        }
    }

