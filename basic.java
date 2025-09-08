public class basic{
    public static void main(String[] args) {
        int i,j;
        for(i=1;i<=5;i++){
            for(j=i;j<5;j++){
                System.out.print(" ");
            }            for(j=1;j<=i;j++){
                System.out.print("* ");
            }            System.out.println();
        }
        System.out .println("This is a right-angled triangle pattern.");
        System.out.println("This pattern is created using nested loops.");  
        System.err.println("This is an error message for demonstration purposes.");
    }
}