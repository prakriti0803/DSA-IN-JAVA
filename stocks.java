
import java.util.Scanner;

public class stocks{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of days");
        int n= sc.nextInt();
        int i, max=0;
         int arr[] =new int[n];
        System.out.println("Enter the price of stocks each day");
        for(i=0; i<n; i++){
            arr[i] =sc.nextInt();
        }
          for ( i = 0; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i]; 
            }
          }
          System.out.println("Selling price: " + max);
           int min=arr[0];
          for ( i = 0; i < n; i++) {
            if (arr[i] < min) {
                min = arr[i]; 
            }
          }
           System.out.println("Cost price: " + min);
    }
}