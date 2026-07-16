package Function1;

public class factNM {

    public static int factorial (int a){
        int ans = 1;
        for(int i=0;i<a;i++){
            ans += ans * i;
        }
        return ans;
    }

    public static void main(String[] args) {
        int x = factorial(5);
        System.out.println(x);
    }
}
