package StringJava;
import java.util.*;

public class ConditionalChange {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char B = sc.next().charAt(0);
        String ans = "";
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch == B){
                ans += '@';
            }else{
                ans += ch;
            }
        }
        System.out.println(ans);
    }
}


//other ways to do this sum
//public class Main {
//    public static void main(String[] args) {
//        // YOUR CODE GOES HERE
//        // Please take input and print output to standard input/output (stdin/stdout)
//        // DO NOT USE ARGUMENTS FOR INPUTS
//        // E.g. 'Scanner' for input & 'System.out' for output
//        Scanner sc = new Scanner (System.in);
//        String a = sc.nextLine();
//        char B = sc.next().charAt(0);
//        StringBuilder sb = new StringBuilder(a);
//        for(int i=0;i<a.length();i++){
//            if(sb.charAt(i)==B){
//                sb.setCharAt(i, '@');
//            }
//        }
//        System.out.print(sb);
//    }
//}


//public class Main {
//    public static void main(String[] args) {
//        // YOUR CODE GOES HERE
//        // Please take input and print output to standard input/output (stdin/stdout)
//        // DO NOT USE ARGUMENTS FOR INPUTS
//        // E.g. 'Scanner' for input & 'System.out' for output
//        Scanner sc = new Scanner (System.in);
//        String a = sc.nextLine();
//        char  b = sc.next().charAt(0);
//        System.out.println(a.replace(b, '@'));
//    }
//}