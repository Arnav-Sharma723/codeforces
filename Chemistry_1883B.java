import java.util.Scanner;

public class Chemistry_1883B {
    public static String palindrome(int n ,int k,String s){
       int ch[]=new int[26];
        int odd_count=0;
        for (int i=0;i<s.length();i++){
            char ch1=s.charAt(i);
          ch[ ch1-'a']++;
        }
        for (int x:ch){
            if (x%2!=0)
                odd_count++;
        }
        if (odd_count-1<=k)
            return "Yes";
 return "No";   }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            String s=sc.next();
            System.out.println(palindrome(n,k,s));
        }
    }
}
