


// Syntax for Arrays -->>

/*
    < Store 5 roll numbers > ---- So, how to store in an array >>

    int[] rons = new int[size];


               OR

    int[] rons2 = {1, 23, 43, 56, 47, 78};


*/

import java.util.Arrays;

public class Array {

    public static void main(String[] args) {
        int[] ros; // declaration of array. ros is getting defined in the stack
        ros = new int[5];

    //for integer arrays, by default value should be zero >>
        System.out.println(ros[1]);   // output - 0

        String[] arr = new String[4];
        System.out.println(arr[1]);
    }

}






