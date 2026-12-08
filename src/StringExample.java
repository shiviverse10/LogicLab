
import java.util.Scanner;

public class StringExample {

    public static void main(String[] args) {
        String message = greet();
        System.out.println(message);

    }

    static String greet(){   // Required asking for string u can give an integer so it is not going to run >>
//        Scanner in = new Scanner(System.in);
        String greeting = "How r u";
        System.out.print("Print the value of greeting: ");
        return greeting;


    }
}
