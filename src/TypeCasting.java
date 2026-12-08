// TypeConversion and TypeCasting :)


import java.util.Scanner;

public class TypeCasting {
    public static void main(cases[] args) {
        Scanner input = new Scanner(System.in);

//        float num = input.nextFloat();
//        int num = input.nextFloat();  // It gives error bcs LHS should be greater than RHS -->>
//          int num = input.nextInt();    // OR If you are asking for integer and gives float so it will not work -:)

       // TypeCasting -->>

//
//          int num = (int) (45.56f);   // this is explicitly cast
//        float num = (int) (45.56f);
//        float num = (float) (45.56f);
//          System.out.println(num);

        // automatic type promotion in expression -->>
//        int a = 257;
//        byte b = (byte) (a);  // 257 % 256 = 1   (reminder of 256 and 257 is 1) , so output is 1
//        System.out.println(b);


//        byte a = 40;
//        byte b = 50;
//        byte c = 100;
//        int d = (a * b) / c;
//
//        System.out.println(d);



//        int number = 'a';
//        int capital = 'A';
//        System.out.println(number);
//        System.out.println(capital);


//        // Java follows Unicode principles - It supports every written languages :)
//        System.out.println("नमस्ते");
//        System.out.println("Bonjour");


//        System.out.println(6 * 45.6);


        // Example for type promotion -->
        byte b = 23;
        char c = 'A';
        short s = 234;
        int i = 1000;
        float f = 5.67f;
        double d = 234.345555;
        long l = 23456777654L;
        double result = (f * c) + (i / b) + (d * l);
        System.out.println((f * c) + " " + (i / b) + " " + (d * l));
        System.out.println(result);


    }
}
