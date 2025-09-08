import java.util.Scanner;
public class linear_search{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n =sc.nextInt();
        int arr[]=new int[n];
        int i, found=0;
        System.out.println("Enter the elements of array");
        for(i=0; i<n; i++){
            arr[i]= sc.nextInt();
        }
        System.out.println("Enter the element to be found");
        int key = sc.nextInt();
        for(i=0; i<n; i++){
            if(arr[i]==key){
                System.out.println("Element found at:" +(i+1));
                found=1;
            }
        }
        if (found!=1){
            System.out.println("illegal search");
        }
    }
}