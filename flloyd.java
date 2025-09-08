public class flloyd{
    public static void main(String[] args) {
        int i, j, num=1;
        for(i=1; i<=5;i++){
            for(j=1; j<=i; j++)
            {
                System.out.print("\t" +num);
                 num++;
            }
            System.out.println();
        }
    }
}