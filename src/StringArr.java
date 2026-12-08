
import java.util.Arrays;
import java.util.Scanner;

public class StringArr {
    public static void main(String[] args) {

           Scanner in = new Scanner(System.in);
        // Array of objects ->>
          String[] str = new String[4];
          for(int i=0; i<str.length; i++){
              str[i] = in.next();
          }
        System.out.println(Arrays.toString(str));

          // Modify
        str[1] = "Shivangi";   // Basically you can get direct reference variable over here and just changing the value, Hence the original one will be changed.
        System.out.println(Arrays.toString(str));
    }
}
