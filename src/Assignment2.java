


import java.util.Scanner;

public class Assignment2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);




        // questions :- 1. Write a program to print whether a number is even or odd, also take input from the user.
        //              2. Take name as input and print a greeting message for that particular name.
        //              3. Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.

        // 1.

//        System.out.print("Enter any number : ");
//        int num = input.nextInt();
//        if(num % 2 == 0){
//            System.out.println("Even number");
//        }else{
//            System.out.println("Odd number");
//        }



        // 2.
//        System.out.println("Enter a name : ");
//        String name = input.next();
//        System.out.println("Hello " + name + "!");


        // 3.

//        System.out.println("Enter P : ");
//        float a = input.nextFloat();
//        System.out.println("Enter T : ");
//        int b = input.nextInt();
//        System.out.println("Enter R : ");
//        float c = input.nextFloat();
//
//        System.out.println("SI = P*T*R/100 = " + (a*b*c)/100);



        // 4. Take in two numbers and an operator (+, -, *, /) and calculate the value. (Use if conditions)

        // Take input from user till user does not press X or x :)
//        int ans = 0;
//        while(true){
//            // take the operator as input --
//
//            System.out.println("Enter the operator: ");
//
//            char op = input.next().trim().charAt(0);
//            if( op == '+' || op == '-' || op == '*' || op == '/' || op == '%'){
//                // input two numbers
//                System.out.print("Enter two numbers: ");
//
//                int num1 = input.nextInt();
//                int num2 = input.nextInt();
//
//
//                if (op == '+') {
//                    ans = num1 + num2;
//                }
//                if(op == '-'){
//                    ans = num1 - num2;
//                }
//                if (op == '*'){
//                    ans = num1 * num2;
//                }
//                if(op == '/'){
//                    if(num2 != 0){
//                        ans = num1 / num2;
//                    }
//                }
//                if(op == '%'){
//                    ans = num1 % num2;
//                }
//            }else if (op == 'x' || op == 'X'){
//                break;
//            }
//            else{
//                System.out.println("Invalid Operation!");
//            }
//            System.out.println(ans);
//        }

//   5. Take two numbers as input and print the largest number :-


//        System.out.println("Enter first number:");
//        int a = input.nextInt();
//
//        System.out.println("Enter second number:");
//        int b = input.nextInt();
//
//        if(a > b) {
//            System.out.println(a + " is largest");
//        } else if(b > a) {
//            System.out.println(b + " is largest");
//        } else {
//            System.out.println("Both are equal");
//        }

        // 6. Input currency in rupees and output in USD


//        System.out.println("Enter amount in INR: ");
//        double rupees = input.nextDouble();
//        double usd = rupees/90;            // 1USD rate = 90 rupees (This is for example, to solve the question);
//        System.out.println("USD = " + usd);

//
//        // 7. To calculate Fibonacci series up to n numbers  ?
//
//              int n = input.nextInt();
//              int p = 0;
//              int c = 1;
//              int count = 2;
//
//
//              while(count <= n){
//                  int temp = c;
//                  c = c + p;
//                  p = temp;
//                  count++ ;
//
//              }
//
//        System.out.println(c);



        // 8. To find out whether the given String is Palindrome or not ?

        System.out.println("Enter a String : ");
        String str = input.next();

    }
}




