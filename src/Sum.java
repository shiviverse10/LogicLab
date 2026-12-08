// Sum of two numbers -->>

import java.util.Scanner;

public class Sum {
    public static void main(cases[] args) {
        Scanner input = new Scanner(System.in);


//        int num1 = input.nextInt();
//        int num2 = input.nextInt();

        float num1 = input.nextInt();  // This conversion is possible because of "TypeConversion" and "TypeCasting"
        float num2 = input.nextInt();

        float sum = num1 + num2;
        System.out.println("Sum = " + sum);

    }
}
