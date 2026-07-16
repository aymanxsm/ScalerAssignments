package Function1;

public class factorialsum {
    static int factorial(int n) {
        int ans = 1;
        for (int i = 1; i <= n; i++) {
            ans = ans * i;
        }
        return ans;
    }
    public static void main(String[] args) {
        int x = factorial(5);
        System.out.print(x);
    }
}
