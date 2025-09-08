import java.util.Scanner;

public class max_subarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int sum=0, max_sum=0;
        
        System.out.println("Enter the elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("\nAll Subarrays are:");

        for (int i = 0; i < arr.length; i++) {
             
            for (int j = i; j < arr.length; j++) {
                
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                    sum = sum + arr[k];
                }
                System.out.println();
                System.out.println("Sum of this sub-array is " +sum);
                
                if(sum>max_sum ){
                    max_sum=sum;
                }
                sum=0;
            }
        }
           System.out.println("Maximum sum is"+ max_sum);
    }
}