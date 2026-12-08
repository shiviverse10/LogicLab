
// Now we Talk about (Arguments) >> Like how we pass value in braces for function call


import java.util.Scanner;

public class Methods1 {
    public static void main(String[] args) {

        int ans = sum3(40, 60); // If you are not providing anything inside the braces after declare the arguments in function so it is going to show error, So provide something inside the braces
        System.out.println(ans);
    }

    // pass the value of numbers when you are calling the method in main()
    static int sum3(int a, int b){     // return type will be an integer, it's taking two values and remember one thing name does not matter u can write any name
        int sum = a + b;
        return sum;
    }
}
