import java.util.*;

public class opprime {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the number");
        int a = sc.nextInt();
        int i,j, Flag =0;
        for (i=2; i<= a; i++) {
            for (j = 2 ; j<=Math.sqrt(i); j++) {
                if (i%j == 0) {
                    Flag = 1;
                    
                } 
            }
            if (Flag == 0) {
                System.out.print(i + ", ");
            } else {
                Flag = 0;
            }

        }
    }
}