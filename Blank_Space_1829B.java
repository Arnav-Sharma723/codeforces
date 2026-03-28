import java.util.Scanner;

public class Blank_Space_1829B {
    public static int countSpaces(int[] arr){
        int spaces=0,i,count=0;
        for(i=0;i<arr.length;i++){
            if(arr[i]==0)
                count++;
            else
                count=0;
            spaces=Math.max(count,spaces);
        }
   return spaces; }
 public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for (int i=0;i<t;i++){
            int n=sc.nextInt();
            int[] arr=new int[n];
            for(int j=0;j<n;j++){
                arr[j]=sc.nextInt();
            }
            System.out.println(countSpaces(arr));
        }
 }
}
