package IfElse2;
import java.util.*;
//Write a program to input from user an integer(n) representing the rating of a person on a platform.
//
//You have to print the category of that person.
//
//If the rating is greater than or equal to 2100 then that person is "grand master".
//If the rating is greater than or equal to 1900 then that person is "candidate master".
//If the rating is greater than or equal to 1600 then that person is "expert".
//If the rating is greater than or equal to 1400 then that person is "pupil".
//If the rating is smaller than 1400 then that person is "newbie".
//NOTE: Print all the chars of the category of the person in lowercase if rating is odd otherwise print in UPPERCASE
public class CodeRating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n%2==0) {
            if (n >= 2100) System.out.println("grand master");
            else if (n >= 1900) System.out.println("candidate master");
            else if (n >= 1600) System.out.println("expert");
            else if (n >= 1400) System.out.println("pupil");
            else if (n < 1400) System.out.println("newbie");
        }
        else {
            if (n >= 2100) System.out.println("GRAND MASTER");
            else if (n >= 1900) System.out.println("CANDIDATE MASTER");
            else if (n >= 1600) System.out.println("EXPERT");
            else if (n >= 1400) System.out.println("PUPIL");
            else if (n < 1400) System.out.println("NEWBIE");
        }
    }
}
