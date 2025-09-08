
import java.util.Scanner;

public class  reverse{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size the of array");
        int n =sc.nextInt();
        int arr[] =new int[n];
        int arr1[] =new int[n];
        System.out.println("Enter the elements of array");
        for (int i=0; i<n; i++){
            arr[i]= sc.nextInt();
        }
        for(int i=n-1; i>=0; i--){
             arr1[n-i-1] =arr[i];
        }
        System.out.println("Reverse of array");
         for (int i=0; i<n; i++){
            System.out.println(arr1[i]);
         }
    }
}