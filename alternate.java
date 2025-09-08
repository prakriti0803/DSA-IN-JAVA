public class alternate{
    public static void main(String[] args) {
        int i, j,k;
        for(i=1; i<5; i++){
            for(j=1; j<=i; j++){
                k=i+j;
            if(k%2==0)
            System.out.print("\t 1");
            else
            System.out.print("\t 0");
            }
            System.out.println();
        }
    }
}