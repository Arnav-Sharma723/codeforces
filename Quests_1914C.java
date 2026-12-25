import java.util.Scanner;

public class Quests_1914C {
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int k=sc.nextInt();
            int a[]=new int[n];
            int b[]=new int[n];
            for (int i=0;i<n;i++){
                a[i]=sc.nextInt();}
            for (int i=0;i<n;i++){
                b[i]=sc.nextInt();
            }
            int maxi=0;
            int sum=0;
            int ans=0;
            for (int i=0;i<Math.min(n,k);i++){
                sum=sum+a[i];
                    maxi=Math.max(maxi,b[i]);
                    ans=Math.max(ans,sum+(k-(i+1))*maxi);
            }
            System.out.println(ans);
        }
    }
}
