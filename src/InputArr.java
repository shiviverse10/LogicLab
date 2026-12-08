
import java.util.Arrays;
import java.util.Scanner;

public class InputArr {
    public static void main(String[] args) {  // String[] args :- This args is actually a string array>>
        Scanner in = new Scanner(System.in);

        // Array of primitives >>
           int[] arr = new int[5];
           arr[0] = 43;
           arr[1] = 23;
           arr[2] = 78;
           arr[3] = 65;
           arr[4] = 10;
           // Internally - [43, 23, 78, 65, 10]
        System.out.println(arr[3]);

        // Can we do it easily without repetition for large number size of array, So we can use for loop :)

        for(int i=0; i<arr.length; i++){    // Sometimes you don't know the actual size of array, So it should be (arr.length)
            arr[i] = in.nextInt();
        }

        // simple way to print this first loop that is:-
        System.out.println(Arrays.toString(arr));

//            for(int i=0; i<arr.length; i++){
//                System.out.print(arr[i] + " "); // Just for printing the value of array
//            }

            // you can directly access the value using for each loop -->
            /*
            for(data_type , reference variable in array){
               System.out.println(ref var in array);
            }
             */


        // This is For Each loop :)
//        for(int num : arr){  // for every element in the array , print the element
//            System.out.print(num + " ");   // here num represent element of the array
//        }

//        System.out.println(arr[5]);   // Index out of bound error
    }
}
