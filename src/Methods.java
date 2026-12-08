
import java.util.Scanner;

public class Methods {

    public static void main(String[] args) {   // Step1 - main function is the first function that is going to run
           int ans = sum2();                      // U calling a function or call the function via braces  // U can call it many times u want and u don't want to copy n paste code again n again in entire code base:)          // Step2 - Hey!! Run the sum method
        System.out.println(ans);
//        sum();
    }



    // Return the value >> Imp point

    static int sum2(){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number 1: ");
        int num1 = in.nextInt();
        System.out.print("Enter number 2: ");
        int num2 = in.nextInt();
        int sum = num1 + num2;
        return sum;    // If, i putting return value over here , it means this function will over or end >>
        // Return means ->> The value of this function call it is going to give me the value which is inside the function

        // If i write something after over the function, so it's not reachable >>
//        System.out.println("This is something better");  // That's why return means function over
    }





    static void sum(){              // so basically sum method is over here , this is going to run line by line //// Any change in the entire code base will be resulting in all the function calls
        Scanner in = new Scanner(System.in);
        System.out.println("Enter number 1: ");
        int num1 = in.nextInt();
        System.out.println("Enter number 2: ");
        int num2 = in.nextInt();
        int sum = num1 + num2;
        System.out.println("The sum = " + sum);
    }



    /*
     Functions or methods define = Access modifier

     access modifier (we'll look in OOP) return_type name() {
        //body
        return statements;
        }

    */



    /* // Functions in java

    return_type name(arguments){
    //body
    return statements;
    }
    */


}
