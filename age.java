
import java.util.Scanner;

public class age{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the birth year");
        int b= sc.nextInt();
         System.out.println("Enter the current year");
        int c= sc.nextInt();
        int f;
        if (b>c){
            int d = 100-b;
            f = d+c;
        }
        else{
            f = c-b;
        }
        System.out.println("The age of person is " +f);
    }
}