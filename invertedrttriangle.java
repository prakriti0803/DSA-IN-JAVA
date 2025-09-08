
// import java.util.Scanner;

public class invertedrttriangle{
public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter the number of rows");
    // int a= sc.nextInt();
    int a=4;
    int i,j;
    for(i=1; i<=a; i++){
        for(j=1; j<=a; j++){
            if(j<=a-i){
                System.out.print(" ");
            }
            else{
                System.out.print("*");
            }
        }
        System.out.println("");
    }
     
}
}