package Pattern1;

import java.util.Scanner;

public class InvertedNumericPyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=1;j<=n-i;j++){
                if(j>1){
                    System.out.print(" ");
                }
                System.out.print(j);

            }
            System.out.println();
        }
    }
}
