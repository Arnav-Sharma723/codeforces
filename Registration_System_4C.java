import java.util.HashMap;
import java.util.Scanner;

public class Registration_System_4C {
   static  HashMap<String,Integer> map=new HashMap<>();
    public static  String username(String name){
        StringBuilder sb=new StringBuilder();
        if (!map.containsKey(name)){
            map.put(name,0);
            return "OK";
        }
       map.put(name,map.get(name)+1);
        sb.append(name).append(map.get(name));
        return sb.toString();

    }
    public static void main (String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=0;i<n;i++){
            String name=sc.next();
            System.out.println(username(name));
        }
    }
}
