package OOps;

/**
 * Over here I will be learning a way to understand how OOPs work
 * I have referred this YouTube video to learn these concepts
 * YouTube Link: https://www.youtube.com/watch?v=CWYv7xlKydw
 *
 * Topics that are covered here would be in Example1 and Example2 files are as follows:
 *  1.Method Declaration
 *  2.Polymorphism
 *  3.Extends - Inheritence relationship
 *  4.Method override
 *  5.Encapsulation in Example3
 *  6.Interfaces - Example4 and Example3
 *
 */

//Super Class is this the one that extends
    // the bottom ones are subclasses
public class Example1 extends Example2{


    //This is a declaration of a Method
    public void myName(){
        System.out.println("Ayman");
    }

    //Polymorphism
    /**
     * creating a method with the same name is polymorphism
     * 'myName' again but with different use case can be created
     *
     * Also called overlaoding a method -- same name different parameters
     *
     * 2nd type of polymorphism is overriding a method that can be done using other class Example2 here.
     * public class sayHi()
     */
    public void myName(String name) {
        System.out.println("My Name is " + name);
    }

    //Method override

    /**
     * this is present in the example2 as well and i have written it here so this is causing it to check
     * the second time it is updated here and overrides it
     */
    public void sayHi() {

    }

    //Main Method to run the above code
    public static void main (String[] args) {
        Example1 e1 = new Example1();
        e1.myName();
        e1.myName("Aleena");
        e1.sayHi();
    }



}


