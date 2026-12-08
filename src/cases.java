

// It is little bit about String in Java and switch stmt also -->>

import java.util.Scanner;

public class cases {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);


//        String fruit = in.next();

//        // It is looking like repetitive , bcs It's not right syntax that's why we use SwitchCases -->>
//        if(fruit.equals("mango")){
//            System.out.println("King of fruits");
//        }
//        if(fruit.equals("apple")){
//            System.out.println("a sweet red fruit");
//        }
//        System.out.println(fruit);


        // Switch Statements -->
//        switch (fruit){
//            case "Mango":
//                System.out.println("King of fruit");
//                break;
//                case "Apple":
//                System.out.println("Sweet red fruit");
//                break;
//            case "Pineapple":
//                System.out.println("Round fruit");
//                break;
//            case "Grapes":
//                System.out.println("Small fruit");
//                break;
//            default:
//                System.out.println("please enter a valid fruit");
//
//        }

        // Another way to write switch stmt :)  Break condition not required over here >>
//
//        switch (fruit){
//            case "Mango" -> System.out.println("King of fruit");
//            case "Apple" -> System.out.println("A sweet red fruit");
//            case "Orange" -> System.out.println("Round fruit");
//            case "Pineapple" -> System.out.println("Big fruit");
//            default -> System.out.println("Please enter a valid fruit");
//
//        }


//        int month = in.nextInt();

//        switch (month){
//
//            case 1 -> System.out.println("January");
//            case 2 -> System.out.println("February");
//            case 3 -> System.out.println("March");
//            case 4 -> System.out.println("April");
//            case 5 -> System.out.println("May");
//            case 6 -> System.out.println("June");
//            case 7 -> System.out.println("July");
//            case 8 -> System.out.println("August");
//            case 9 -> System.out.println("September");
//            case 10 -> System.out.println("October");
//            case 11 -> System.out.println("November");
//            case 12 -> System.out.println("December");
//        }


        // For multiple lines of code use curly braces >>
//        switch (month){
//
//            case 1 -> {
//                System.out.println("January");
//            }
//            case 2 -> {
//                System.out.println("February");
//            }
//            case 3 -> {
//                System.out.println("March");
//            }
//            case 4 -> {
//                System.out.println("April");
//            }
//            case 5 -> {
//                System.out.println("May");
//            }
//            case 6 -> {
//                System.out.println("June");
//            }
//            case 7 -> {
//                System.out.println("July");
//            }
//            case 8 -> {
//                System.out.println("August");
//            }
//            case 9 -> {
//                System.out.println("September");
//            }
//            case 10 -> {
//                System.out.println("October");
//            }
//            case 11 -> {
//                System.out.println("November");
//            }
//            case 12 -> {
//                System.out.println("December");
//            }
//        }



        // If we would not be use break condition -->  This is also one of the cases in the switch stmt


//        int day = in.nextInt();


//        switch (day){    // That's the benefit of not putting a break condition >>
//                case 1:
//                case 2:
//                case 3:
//            case 4:
//            case 5:
//                System.out.println("Weekday");
//                break;
//            case 6:
//            case 7:
//                System.out.println("Weekends");
//                break;
//        }



//        switch (day){
//
//            // This syntax is much better than another ones >>
//            case 1, 2, 3, 4, 5 -> System.out.println("Weekdays");
//            case 6, 7 -> System.out.println("Weekends");
//        }


        int year = in.nextInt();

        switch (year){
            case 1, 2, 3, 4, 5 -> System.out.println("Genz");
            case 6, 7 -> System.out.println("GenAlpha");

        }
    }
}
