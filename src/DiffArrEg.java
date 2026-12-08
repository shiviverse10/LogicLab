
// Syntax for 2D Array -->
   /*
      1 2 3
      4 5 6
      7 8 9
   */

    /*
      int[][] arr = new int[][]
                  OR
      int[][] arr = {
                 {    },
                 {    },
                 {    }
                };
     */



// It is all about 2D arrays in java :)


import java.util.Arrays;
import java.util.Scanner;

public class DiffArrEg {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
//        int[][] arr = new int[3][];
//
//        int[][] arr2D = {
//            {1, 2, 3},   // number of col in first row is = 3 // total rows = 3
//            {4, 5},      // number of col in second row is = 2
//            {6, 7, 8, 9} // 2nd index -> arr2D[2] = {6, 7, 8, 9}  // number of col in third row is = 4
//        };

//        System.out.println(Arrays.toString(arr));


        int[][] arr = new int[3][3];
        System.out.println(arr.length); // So, length of the array is = number of rows

        // Inputs in 2D Arrays -->>


        // Input >>
        for(int row = 0; row < arr.length; row++){   // Basically we need to do this thing for every index of my original array
            // for each col in every row ->
             for(int col=0; col<arr[row].length; col++){
                 arr[row][col] = in.nextInt();
             }
        }


        // output >>

//        for(int row = 0; row < arr.length; row++){   // Basically we need to do this thing for every index of my original array
//            // for each col in every row ->
//            for(int col=0; col<arr[row].length; col++){
//                System.out.print(arr[row][col] + " ");
//            }
//            System.out.println();
//        }

        // we can replace these thing (output code) using (arrays.tostring) :)

        // Output >>

//        for(int row = 0; row < arr.length; row++){
//            System.out.println(Arrays.toString(arr[row]));
            /*
            This is actually printing above entire For loop is same as ( for(int col=0; col<arr[row].length; col++){
               System.out.print(arr[row][col] + " ");
           })
           which is used in output

             */


            // Same thing using enhance For loop >>
            for(int[] a : arr){   // int[] a : arr (small a is inside the array Datatype is - Array itself
                System.out.println(Arrays.toString(a));

        }
    }
}
