import java.util.Scanner;

public class String_task_118A {
    public static String replaceString(String s){
        StringBuilder sb=new StringBuilder();
        int len=s.length();
       String input=s.toLowerCase();
       String vowels="aeiouy";
       for(int i=0;i<len;i++){
          char c=input.charAt(i);
          if(vowels.indexOf(c)==-1){
              sb.append('.');
              sb.append(c);
          }
       }return sb.toString();

}
public static void main (String args[]){
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    System.out.println(replaceString(s));
}}
