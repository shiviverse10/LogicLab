


public class Shadowing {
    static int x = 90; // This will be shadowed at line 9 bcs the lower level is overriding the upper level.    :)    // X is going to be available for everything that is inside the block of "x". >>
    public static void main(String[] args) {   // this scope is overlapping for above x and another x.
        System.out.println(x);   // basically this is printing the value of class variable "x" // output = 90
        int x = 40; // the class variable at line 5 is shadowed by this
        System.out.println(x);   // output = 40
        fun();

    }

    static void fun(){
        System.out.println(x);
    }
}
