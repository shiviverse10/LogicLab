//
//import java.util.Scanner;
//
//public class Questions {
//    public static void main(String[] args) {
//
//        // Q1 - Take input of 2 numbers and print the sum >>
//        Scanner in = new Scanner(System.in);
//
//        int num1, num2, sum;
//
//
//        System.out.println("Enter number 1: ");
//        num1 = in.nextInt();
//        System.out.println("Enter number 2: ");
//        num2 = in.nextInt();
//        sum = num1 + num2;
//        System.out.println("The sum = " + sum);
//
//
//        // In coding Dry means - Don't repeat yourself :)
//
//    }
//}


// Q:- Number should be prime or not ????

//
//     import java.util.Scanner;
//
//         public class Questions{
//             public static void main(String[] args) {
//                 Scanner in = new Scanner(System.in);
//                 int n = in.nextInt();
//                 boolean ans = isPrime(n);
//                 System.out.println(ans);
//             }
//
//             static boolean isPrime(int n){
//                 if(n <= 1){
//                     return false;
//                 }
//
//                 int c = 2;
//                 while(c * c <= n){
//                     if(n % c == 0){
//                         return false;
//                     }
//                     c++;
//                 }
//                 return c * c > n;
//
//             }
//}



// Print all the 3 digits Armstrong numbers >>c



//import java.util.Scanner;
//
//public class Questions{
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        int n = in.nextInt();
//        boolean ans = isPrime(n);
//        System.out.println(ans);
//
////        System.out.println(isArmstrong(n));
//
//
//        for(int i = 100; i < 1000; i++){
//            if (isArmstrong(i)) {
//                System.out.println(i + " ");
//            }
//        }
//    }
//
//
//    // Print all the 3 digits Armstrong numbers :)
//
//    static boolean isArmstrong(int n){
//        int original = n;
//        int sum = 0;
//
//        while(n > 0){
//            int rem = n % 10;
//            n = n % 10;
//            sum = sum + rem*rem*rem;
//        }
//
//        if(sum == original){
//            return true;
//        }
//        return false;
//
//
//        // OR
//       return sum == original;
//    }
//
//    static boolean isPrime(int n){
//        if(n <= 1){
//            return false;
//        }
//
//        int c = 2;
//        while(c * c <= n){
//            if(n % c == 0){
//                return false;
//            }
//            c++;
//        }
//        return c * c > n;
//
//    }
//}



public class Questions {

    public static void main(String[] args) {

        // Print all the 3-digit Armstrong numbers

        for (int i = 100; i < 1000; i++) {

            if (isArmstrong(i)) {
                System.out.println(i);
            }
        }
    }

    static boolean isArmstrong(int n) {

        int original = n;
        int sum = 0;

        while (n > 0) {

            int rem = n % 10;
            n = n / 10;

            sum = sum + rem * rem * rem;
        }

        return sum == original;
    }
}






