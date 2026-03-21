import java.util.HashSet;
import java.util.Scanner;

public class BoyOrGirl_1 {
    private static String checkGender(String username){
        HashSet<Character> set=new HashSet<>();
        char ch;
        int i,count=0;
        for(i=0;i<username.length();i++){
            ch=username.charAt(i);
            if(set.contains(ch))
                continue;
            set.add(ch);
            count++;
        }
        if(count%2==0)
            return "CHAT WITH HER!";
        return "IGNORE HIM!";
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String username=sc.next();
        System.out.println(checkGender(username));
 sc.close();   }

}
