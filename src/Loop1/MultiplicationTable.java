package Loop1;

import java.util.Scanner;

//Problem Description
//
//Take a number A as input, print its multiplication table having the first 10 multiples.
public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<=10;i++){
            System.out.println(n+"x"+i+"="+n*i);
        }
    }
}
