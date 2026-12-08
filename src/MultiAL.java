
import java.util.ArrayList;
import java.util.Scanner;


public class MultiAL {
    public static void main(String[] args) {
         Scanner in = new Scanner(System.in);
        // Previously it will Integer of Integer and In MultiDimensional ArrayList, It will be Arraylist of Arraylist

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        //Initially it is going to be empty, So I would have to initialize it :)

        // Initialization   :- If you don't initialize obviously by default value is going to be null.
       // If, I don't add this list so code will give me error
        for (int i = 0; i < 3; i++) {
            list.add(new ArrayList<>());
        }


        // Add element :)
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                list.get(i).add(in.nextInt());   // Get the Arraylist at the index (i) and add something into it....
            }
        }
        System.out.println(list);

        // So Multi-dimensional arrays can be printed similarly with the println Multi-dimensional ArrayList ::
        
    }
}
