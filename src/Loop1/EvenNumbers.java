package Loop1;

import java.util.Scanner;
//Problem Description
//Write a program to print all even numbers from 1 to N where you have to take N as input from the user.
//Note: Use while-loop OR for-loop, according to session flow.
//
//Note: You can use int(input()) for obtaining user input of number N.
public class EvenNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            if(i%2==0){
                System.out.println(i);
            }
        }
    }
}
