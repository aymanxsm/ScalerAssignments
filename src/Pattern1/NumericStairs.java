package Pattern1;

import java.util.Scanner;

public class NumericStairs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=1;j<=i;j++){
                //we write i!=j because we dont want extra space in the end
                if(i!=j){
                System.out.print(j+" ");
                }
            }
            System.out.println();
        }
    }
}
