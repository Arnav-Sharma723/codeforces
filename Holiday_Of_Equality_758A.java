import java.util.Scanner;

public class Holiday_Of_Equality_758A {
    public static int coins(int arr[],int n){
        int maxVal=0,totalCoins=0,diff=0;
        if(n==1)
            return 0;
        for (int i=0;i<n;i++){
            if(arr[i]>maxVal)
                maxVal=arr[i];
        }
        for (int i=0;i<n;i++){
            totalCoins+=(maxVal-arr[i]);
        }
    return totalCoins;  }
    public static void main(String[] args ){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(coins(arr,n));

    }
}
