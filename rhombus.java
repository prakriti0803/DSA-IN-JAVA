public class rhombus{
    public static void main(String[] args) {
        int i, j,s;
        for ( i = 0; i < 4; i++) {
            // print spaces
            for ( s = 0; s < 4 - i - 1; s++) {
                System.out.print(" ");
            }
            // print stars
            for ( j = 0; j < 4; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}