import java.util.Scanner;

public class One_And_Two_1788A {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            int a[]=new int[n];
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }
            int totaltwos=0;
            int currenttwos=0;
            for(int i=0;i<n;i++){
                if(a[i]==2)
                    totaltwos++;
            }
            int ans=-1;
            for(int i=0;i<n;i++){
            if(a[i]==2)
                currenttwos++;

            if(currenttwos==(totaltwos-currenttwos)){
                ans=i+1;
            break;}}
System.out.println(ans);
        }
    }
}
