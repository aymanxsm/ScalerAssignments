package Test;

public class eg {

    //practicing methods
    static void multipler(int a, int b) {

        System.out.println(a * b);
    }

    static void add(int c, int d) {

        System.out.println(c + d);
    }

    public static void main(String[] args) {
        multipler(1, 3);
        multipler(3, 5);
        multipler(7, 9);
        add(7, 7);
        String shout = Upper("hello what is up man");
        System.out.println(shout);
    }


    public static String Upper(String s) {
        return s.toUpperCase();
    }
}
