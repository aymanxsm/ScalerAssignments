package Pattern1;
import java.util.Scanner;

public class Leading2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=i;j<n;j++){
                System.out.print("*");
            }
            for(int x=1;x<=i;x++){
                System.out.print("$");
            }
            System.out.println();
        }
    }
}
