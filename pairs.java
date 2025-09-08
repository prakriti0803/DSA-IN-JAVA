
import java.util.Scanner;

public class  pairs{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size the of array");
        int n =sc.nextInt();
        int arr[] =new int[n];
        System.out.println("Enter the elements of array");
        for (int i=0; i<n; i++){
            arr[i]= sc.nextInt();
        }
        System.out.println("All pairs in the array:");
        for(int i=0; i<n; i++){
            for(int j= i+1; j<n; j++){
                 System.out.println("(" + arr[i] + "," + arr[j] + ")");
            }
        }
    }
}