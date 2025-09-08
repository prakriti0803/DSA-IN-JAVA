import java.util.*;
public class bitodec {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a binary number");
        int a = sc.nextInt();
        int i = 0;
        int sum = 0;
      while(a>0){
        int n = a%10;
        int d = n * (int)Math.pow(2,i);
        sum = sum + d;
        a = a/10;
        i++;
      }
      System.out.println("Decimal equivalent: " + sum);
    } 
}