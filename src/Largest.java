
import java.util.Scanner;

public class Largest {
    public static void main(cases[] args) {
        Scanner in = new Scanner(System.in);

        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();

        // Q :- Find the largest numbers
//        int max = a;
//        if(b>max){
//            max = b;
//        }
//        if(c>max){
//            max = c;
//        }

        // OR second method to do this question is -->
//        int max = 0;
//        if(a>b){
//            max = a;
//        }else{
//            max = b;
//        }
//        if(c>max){
//            max = c;
//        }

        // OR
        int max = Math.max(c, Math.max(a,b));
        System.out.println(max);
    }
}
