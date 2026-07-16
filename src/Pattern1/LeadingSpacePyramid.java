package Pattern1;

import java.util.Scanner;

public class LeadingSpacePyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=i;j<n-1;j++){
                System.out.print(" ");
            }
            for(int x=0;x<=i;x++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
