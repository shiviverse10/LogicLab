//
//
//public class Loops {
//    public static void main(String[] args) {
//          int s = 10;
//        if (s == 10){
//           System.out.println("Hello world");
//       }
//
//
//        // While loop -->>
//
//     int count = 1;
//      while(count <= 10){   // This is another way to write this condition while (count != 10)
//          System.out.println(count);
//          count++;
//       }
//
//
//        // For loop -->>
//        for (int count = 1; count != 20 ; count++){
//            System.out.println(count);
//        }
//
//
//    }
//}



// LOOPS in Java --:)

import java.util.Scanner;

public class Loops{
    public static void main(cases[] args) {
//        Scanner input = new Scanner(System.in);
        /*
        Syntax of For loops -->>
        for(initialization; condition; updating or increment/ decrement){
             //body
        }


        */


        //Questions in loops -->> Print numbers from 1 to 5
//        for(int i = 1; i <= 5; i+=2){
//            System.out.println(i);
//        }

        // print numbers from 1 to n -->>
        Scanner input = new Scanner(System.in);

//        int n = input.nextInt();
//
//        for(int num = 1; num <= n ; num++) {
//            System.out.print(num + " ");
//            System.out.println("Hello World");
//        }


        /*
         While loop :)

         -- Syntax of While loop -->>

         while(condition){
         //body
         }

        */
//        int i = 1;
//        while(i<=5){
//            System.out.println(i);
//            i++;
//        }



        /* do-while loop -->>

        Syntax of do-while loop :)

         do{
          //body
         }while (condition);

         */


        /* Why we use do-while loop over while or when will we use while loop ??
          In do-while loop it is going to execute at least once..... -->> so it will execute at least once.

         */

//        int n = 1;
//        do{
//            System.out.println(n);
//            n++;
//        } while(n<=5);


        int n = 1;
        do{
            System.out.println("Hello World");
        } while(n!=1);

        // In which definitely have to one time the loop running, in that case you can use a do-while loop :)

    }
}
