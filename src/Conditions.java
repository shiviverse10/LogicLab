
import java.util.Scanner;


public class Conditions {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        /*
        Syntax of IF statements -->>

        if(boolean expression T or F){
        // body
        }else{
        // do this
        }
       */


//        int salary = 45000;
//        if(salary > 10000){
//            salary = salary + 2000;
//        }else{
//            salary = salary + 1000;
//        }


        // Multiple if-else stmts -->>
        int salary = 65000;

        if(salary > 10000){
            salary += 2000; // salary = salary + 2000
        }else if(salary > 20000){
            salary += 3000;
        }else{
            salary += 1000;
        }
        System.out.println(salary);
    }
}
