// This is also about the functions or methods in java -->>

import java.util.Scanner;

public class GreetingFunc {
    public static void main(String[] args) {
//       greeting();
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the name: ");
        String name = in.next();
//        String personalised = myGreet("Shivangi"); //OR
        String personalised = myGreet(name);   // In which this name is not same as name which is inside the function call
        System.out.println(personalised);

    }

    static String myGreet(String name ){    // They both (name) are different and work internally >>
           String message = "Hello " + name;
           return message;
    }



//    static void greeting() { // 1 ->> Static - It is just used to displaying for me something // 2 ->> If u want only display something and don't want to return anything u can use void >>
//
//       System.out.println("Hello World!");
//    }





}
