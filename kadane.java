
import java.util.Scanner;

public class kadane{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];     
        int cs=0, ms=0, max=0;   
        System.out.println("Enter the elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            if(arr[i]<0){
                ms=ms+0;
                cs=cs+0;
            }
            else{
                cs=cs+arr[i];
                ms=ms+arr[i];
                if(ms>max){
                    max=ms;
                }
            }
        }
        System.out.println("Maximum sum is"+max);
    }
}