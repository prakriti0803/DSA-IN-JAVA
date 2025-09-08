
import java.util.Scanner;

public class reversesum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();
        pallin(num);
    }

    public static void pallin(int num){
        int original = num;
        int digit, rev = 0;
        while (num > 0){
            digit = num % 10;
            rev = (rev * 10) + digit;
            num = num / 10;
        }
        if (rev == original){
            System.out.println(rev + " is a palindrome");
        }
        else{
            int sum = original + rev;
            pallin(sum);
        }
    }
}