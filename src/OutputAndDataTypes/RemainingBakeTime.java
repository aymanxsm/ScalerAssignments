package OutputAndDataTypes;//Problem Description
//
//        You're going to write some code to help you cook a gorgeous lasagna from your favorite cookbook. According to your cookbook, the Lasagna should be in the oven for 40 minutes.
//        Given the time (in minutes), the lasagna has been in the oven, find how many more minutes the lasagna still needs to bake for.

import java.util.Scanner;
public class RemainingBakeTime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();
        int ans = 40 - input;
        System.out.println(ans);
    }
}
