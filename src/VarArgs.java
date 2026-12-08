// Topic - Variable length Arguments >>


import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
//        fun(3, 4, 5, 6, 7, 74, 56, 323);  // More than 0 arguments :)
//        fun();  // If there is 0 argument it will also work, it will be print an empty array.

        multiple(23, 10, "Shivangi", "Shivi");
        }


    // If you want to have a mix of arguments >> Basically you have normal arguments is here and keyword arguments as well :)
    static void multiple(int a, int b, String...v){   // In between arguments i can't insert variable length arguments bcs variable level arguments must be last in the list, that's why variable arguments come at the end:)
        System.out.println(Arrays.toString(v));
    }

    static void fun(int ...v){  // We are just implicitly declare array of int
        System.out.println(Arrays.toString(v));
    }
}
