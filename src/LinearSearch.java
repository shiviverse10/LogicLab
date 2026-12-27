//
//import java.util.Arrays;
//
//
//public class LinearSearch {
//    public static void main(String[] args) {
//        // Write your code here :)
////         int[] nums = {10, 12, 16, 34, 76, 58, -12, -11, 28};
////         int target = 76;
////         int ans = linear(nums, target);
////        System.out.println(ans);
////
////
////    }
////
////    // search in the array >>  return the index if item found otherwise item not found return -1 ;
////    static int linear(int[] arr, int target) {
////        if (arr.length == 0) {
////            return -1;
////
////        }
////
////        // run a for loop :)
////        for (int index = 0; index < arr.length; index++) {
////            // check for element at every index if it is = target
////            int element = arr[index];
////            if(element == target){
////                return index;
////            }
////
////        }
////
////        // this line will execute if none of the return stmt above have executed
////        // hence the target not found
////        return -1;
//
//
//
//
//
//        // search the target and return the element :)
//
////        int[] nums = {10, 12, 16, 34, 76, 58, -12, -11, 28};
////        int target = 76;
////        int ans = linear2(nums, target);
////        System.out.println(ans);
////
////
////    }
////
////    // search in the array >>  return the index if item found otherwise item not found return -1 ;
////    static int linear2(int[] arr, int target) {
////        if (arr.length == 0) {
////            return -1;
////
////        }
////
////        // run a for loop (enhanced for loop)  :)
////        for (int element : arr) {
////            // check for element at every index if it is = target
////            if (element == target) {
////                return element;
////            }
////
////        }
////
////        // this line will execute if none of the return stmt above have executed
////        // hence the target not found
////        return Integer.MAX_VALUE; // bcs -1 may be the item in the array >>
//
//
//        // search the target and return the true and false :)
//        int[] nums = {10, 12, 16, 34, 76, 58, -12, -11, 28};
//        int target = 76;
//        boolean ans = linear3(nums, target);
//        System.out.println(ans);
//
//
//    }
//
//    // search in the array >>  return the index if item found otherwise item not found return -1 ;
//    static boolean linear3(int[] arr, int target) {
//        if (arr.length == 0) {
//            return false;
//
//        }
//
//        // run a for loop (enhanced for loop)  :)
//        for (int element : arr) {
//            // check for element at every index if it is = target
//            if (element == target) {
//                return true;
//            }
//
//        }
//
//        // this line will execute if none of the return stmt above have executed
//        // hence the target not found
//        return false;
//
//
//    }
//}



// String - You can imagine it as like an array of characters.
// arr.length use for array datatype.
// So, (.length) is just a simple function.

//   Some questions of LinearSearch :   Q1 - Search in String :)


        import java.util.Arrays;
        public class LinearSearch{
            public static void main(String[] args) {
                 String name = "Shivangi";
                 char target = 'a';
                System.out.println(search(name, target));

            }
            static boolean search(String str, char target){      // Why arr.length not having the brackets >> bcs this is a variable and str.length() have brackets >> bcs this is a function in string class :)
                if(str.length() == 0){
                    return false;
                }
                for (int i = 0; i < str.length(); i++) {
                    if(target == str.charAt(i)){  // If you want to get a charAt(i) at a particular index of any string, so you can use a (charAt(i)) method :)
                        return true;
                    }
                    
                }
                return false;

            }
        }


