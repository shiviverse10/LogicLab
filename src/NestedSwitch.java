
// Nested Switch - Switch case inside of switch case.

import java.util.Scanner;

public class NestedSwitch {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int empID = in.nextInt();
        String Dept = in.next();

        switch (empID){

            case 1:
                System.out.println("Shivangi");
                break;
                case 2:
                System.out.println("Shivi");
                break;
                case 3:
                System.out.println("Shiv");
                break;
            case 4:
                System.out.println("Emp no 4");
                switch(Dept){
                    case "IT":
                        System.out.println("IT Dept");
                        break;
                        case "Management":
                        System.out.println("Management dept");
                        break;
                    default:
                        System.out.println("No department enter");
                }
                break;
            default:
                System.out.println("Enter correct empID");
        }

    }
}
