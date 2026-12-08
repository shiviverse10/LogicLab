

import java.util.Scanner;
import java.util.Arrays;


// Why we use arr.length and arr[row].length in arrays ??


public class ColNoFixedSize {
    public static void main(String[] args) {

//        int[][] arr = new int[3][];


        // OR

        int[][] arr = {
                {1,2,3,4},
                {5,6},
                {7,8,9}
        };


        for(int row = 0; row < arr.length; row++){    // arr.length means or length means number of rows
                for(int col = 0; col < arr[row].length; col++){   // arr[row].length means size of row or arr[0] = {1,2,3,4} this is the actual meaning :)   so, basically size of the row is 4.
                    System.out.print(arr[row][col] + " ");
                }
            System.out.println();
        }

    }
}
