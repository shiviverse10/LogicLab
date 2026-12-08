
import java.util.Scanner;

public class Temperature {
    public static void main(cases[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Please enter temp in C : ");
        float tempC = in.nextFloat();

        //Fahrenheit to Celsius formula -->>
        float tempF = (tempC * 9/5) + 32;
        System.out.println(tempF);

    }
}
