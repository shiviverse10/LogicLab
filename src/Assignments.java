
import java.sql.SQLOutput;
import java.util.Scanner;


// Q1 :- Input a year and find whether it is a leap year or not.
public class Assignments {
    public static void main(String[] args) {
//        System.out.println("Shivi");
          Scanner input = new Scanner(System.in);

//        System.out.println("Enter any year : ");
//        int year = input.nextInt();
//        if(year % 4 == 0){
//            System.out.println("This is a leap year");
//        }else{
//            System.out.println("This is not leap year");
//        }


//        if (year % 400 == 0) {
//            System.out.println("Leap year");
//        }
//        else if (year % 100 == 0) {
//            System.out.println("Not a leap year");
//        }
//        else if (year % 4 == 0) {
//            System.out.println("Leap year");
//        }
//        else {
//            System.out.println("Not a leap year");
//        }





        // Q2 :- Take two numbers and print the sum of both.
//
//        System.out.println("Enter the value of num1 : ");
//        int num1 = input.nextInt();
//        System.out.println("Enter the value of num2 : ");
//        int num2 = input.nextInt();
//
//        System.out.println("Sum of both numbers = " + (num1 + num2));


        // Q3 :- Take a number as input and print the multiplication table for it.

//        System.out.println("Enter a number : ");
//        int number = input.nextInt();
//        for(int i = 1; i <= 10; i++){
//            System.out.println(number * i);
//        }


        // Q4 :- Take 2 numbers as inputs and find their HCF and LCM.
          // ?????????????????

//        System.out.println("Enter first number : ");
//        int num1 = input.nextInt();
//        System.out.println("Enter second number : ");
//        int num2 = input.nextInt();



        // Q5 :- Keep taking numbers as inputs till the user enters ‘x’, after that print sum of all.
        // ????????????
        System.out.println("Enter any number : ");
        int sum = 0;

        while (true) {
            String num = input.next();

            if (num.equals("x")) {
                break;
            }

            sum = sum + Integer.parseInt(num);
        }

        System.out.println("Sum = " + sum);



    }
}
