package Patterns2;
/** hello this is fine right?
 * no this is not fine what are you doing here????
 */

import java.util.Scanner;

public class CharacterPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            char ch = 'A';
            for(int j=0;j<i;j++){
                System.out.print(ch+" ");
                ch ++;
            }
            System.out.println();
        }
    }
}
