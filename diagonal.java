
import java.util.Scanner;

public class diagonal{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the size of 2D array");
        int n = sc.nextInt();
        int arr[][] = new int[n][n];
        int i, j, sp=0, ss=0;
        for (i =0; i<n; i++){
            for(j=0; j<n; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        for (i =0; i<n; i++){
            for(j=0; j<n; j++){
                if(i==j){
                    sp=sp+arr[i][j];
                }
            }
        }
        for (i =0; i<n; i++){
            for(j=0; j<n; j++){
                if(i+j==(n-1)){
                    ss=ss+arr[i][j];
                }
            }
        }
        System.out.println("Sum of primary diagonal is"+sp);
        System.out.println("Sum of secondary diagonal is"+ss);

    }
}