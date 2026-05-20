import java.util.Scanner;
public class Odd_Queries_1807D {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t -->0){
            int n=sc.nextInt();
            int q=sc.nextInt();
            int[] a=new int[n];
            long[] b=new long[n+1];
            long sum=0;
            long ans=0;
            for(int i=0;i<n;i++) {
                a[i] = sc.nextInt();
                sum=sum+a[i];
                b[i+1]=sum;
            }
            while(q-->0){
                int l=sc.nextInt();
                int r=sc.nextInt();
                int k=sc.nextInt();
                long sum1=b[r]-b[l-1];
                ans=sum-sum1+ (long) (r - l + 1) *k;
                if(ans%2==0)
                    System.out.println("NO");
                else
                    System.out.println("YES");
            }
        }
    }
}
