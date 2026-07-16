package IfElse1;
import java.util.Scanner;
public class CalculateAttendance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int n = sc.nextInt();
        int cal = 0;
//        cal = ((n * 1.0) / t)) * 100;
        if(cal>=75){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
}
