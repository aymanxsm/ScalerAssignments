package OutputAndDataTypes;//Problem Description
//
//        Given total bills amount and amount of a single bill. Print number of bills.
//
//        Note : The total amount is equally splitted in all bills. The number of bills should be an integer value.
//
//        Input Format
//
//        The first line contains a real number N denoting the total budget.
//        The second line contains an integer M denoting the value of a single bill.


import java.util.Scanner;
public class NumberOfBills {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float TotalBill = sc.nextFloat();
        int SingleBill = sc.nextInt();
        int ans = (int) TotalBill/SingleBill;
        System.out.println(ans);
    }
}
