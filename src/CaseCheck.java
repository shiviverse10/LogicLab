


import java.util.Scanner;
public class CaseCheck {
    public static void main(cases[] args) {
        Scanner in = new Scanner(System.in);
        char ch = in.next().trim().charAt(0);

//        System.out.println(in.nextLine().trim());   // trim is basically used to remove extra spaces that are at the end of these words.


//        String word = "hello";
//        System.out.println(word.charAt(2));


        if(ch >= 'a' && ch <= 'z'){
            System.out.println("Lowercase");
        }else{
            System.out.println("Uppercase");
        }
    }
}

//
//import java.util.Scanner;
//
//public class CaseCheck{
//    public static void main(String[] args) {
//
//        Scanner in = new Scanner(System.in);
//        int a = 20;
//        int b = 40;

//        if(a == 20 && b == 40){   // In AND (&&) operator both conditions must be true >>
//            System.out.println("Hello World");
//        }else{
//            System.out.println("Nothing");
//        }

//        if(a == 20 || b == 30){   // In OR (||) operator only one condition must be true >>
//            System.out.println("Shivi");
//        }else{
//            System.out.println("N");
//        }

//   Not equals too (!) operators >> Conditions reverse :)

//        if(a != 35){
//            System.out.println("Hello!");
//        }
//
//
//    }
// }


