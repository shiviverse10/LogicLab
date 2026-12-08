
import java.util.Scanner;
public class CountNums {

    public static void main(cases[] args) {
        Scanner in = new Scanner(System.in);

//        int n = 1385757879; OR
        int n = 3454545;

        int count = 0;
        while(n > 0){
            int rem = n % 10;
            if(rem == 5){
                count++;
            }
            n = n/10; // n /= 10:)
        }
        System.out.println(count);
    }

}
