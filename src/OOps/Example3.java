package OOps;

public class Example3 implements Example4{

    //public private these are called access modifiers
    //private can be accessed in the same file only.
    //private cannot be accessed in other file but we can use setters and getters to set and get the
    //flavor in other file also called *encapsulation*

    private String flavor;

    public void openBag(){
        System.out.println("Bag is open");
    }
    public static void main(String[] args) {
        Example3 e3 = new Example3();
        e3.openBag();
    }
}
