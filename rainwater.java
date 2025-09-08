
import java.util.Scanner;

public class rainwater{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of bars");
        int n = sc.nextInt();
        int arr[] = new int[n];
        int leftMax[] = new int[n];
        int rightMax[] = new int[n];
        
        System.out.println("Enter the height of bars");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
    
        leftMax[0] = arr[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i-1], arr[i]);
        }
        
       
        rightMax[n-1] = arr[n-1];
        for (int i = n-2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i+1], arr[i]);
        }

        int totalWater = 0;
        for (int i = 0; i < n; i++) {
            int waterLevel = Math.min(leftMax[i], rightMax[i]);
            if (waterLevel > arr[i]) {
                totalWater += waterLevel - arr[i];
            }
        }
        
        System.out.println("Total trapped rainwater: " + totalWater + " units");
    }
}