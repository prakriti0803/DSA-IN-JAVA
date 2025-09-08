
import java.util.Scanner;

public class dectobi{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a decimal number");
        int a = sc.nextInt();
        int number =0;
        int i=0;
        while (a>0){
            int n = a%2;
            number = n*(int)Math.pow(10,i)+number;
            a=a/2;
            i++;
        }
         System.out.println("The converted binary number is  "+ number);
    }
}