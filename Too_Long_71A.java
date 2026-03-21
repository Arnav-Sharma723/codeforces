import java.util.Scanner;

public class Too_Long_71A {
    public static String abbreviation(String word){
        int len=word.length();
        if(len<=10)
            return word;
      char ch;
      StringBuilder sb=new StringBuilder();
     sb.append(word.charAt(0));
     sb.append(len-2);
     sb.append(word.charAt(len-1));
     return sb.toString();
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            String word=sc.next();
            System.out.println(abbreviation(word));
        }
    }
}
