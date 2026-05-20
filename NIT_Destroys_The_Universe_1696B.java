import java.util.Scanner;

public class NIT_Destroys_The_Universe_1696B {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int[] a =new int[n];
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }
            int countofZeroes=0;
            for (int i=0;i<n;i++){
                if (a[i]==0)
                    countofZeroes++;
            }
            boolean foundzero=false;
            int left=0;
            int right=n-1;
            while (left<n&&a[left]==0){
                left++;
            }
            while (right>=0&&a[right]==0){
                right--;
            }
            for (int i=left;i<=right;i++){
                if(a[i]==0){
                    foundzero=true;
                    break;
                }}
                if(countofZeroes==n)
                    System.out.println("0");
                else if(!foundzero)
                    System.out.println("1");
                else
                    System.out.println("2");
            }
        }
    }

