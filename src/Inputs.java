// How to take input from the user -->>

import java.util.Scanner;
public class Inputs {
    public static void main(cases[] args) {
        Scanner input = new Scanner(System.in);
//        System.out.print("Please enter some input : ");
//        int rollno = input.nextInt();
//        System.out.println("Your roll no is " + rollno);

//        String name = input.nextLine();
//        System.out.println("Your name is " + name);

//        int a = 10; // a is identifier and 10 is the literals in java :)
//        System.out.println(a);


//        int a = 234_000_000;   // If i can 234,000,000 syntactically this is not correct in java so we should write over 234_00_00 bcs underscore will allow us to run the program :)
//        System.out.println(a);


        // String -->>
//        String name = input.nextLine();
//        System.out.println(name);


        // Float -->>
//        float marks = input.nextFloat();
//        System.out.println(marks);

        // Double -->>
        double largeDecimalNumbers = input.nextDouble();
        System.out.println(largeDecimalNumbers);

    }
}
