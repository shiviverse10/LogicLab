

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Scanner;


public class ArrayListEg {
    public static void main(String[] args) {
           /*
               Syntax for ArrayList :)

               ArrayList<Integer> list = new ArrayList<>();    // (new ArrayList) is an object and list is a reference variable which is pointing towards the object.  // Constructor basically means all the initial values that u will be defined specifically for this object (new ArrayList) , you can add it in a Constructor so this is basically a constructor being called...... For now Constructor we will cover in OOPS.

              // Explanation of syntax =  ArrayList<Integer> means I want to create an arrayList of integer datatype, after that I'm creating a (new) object of this and new ArrayList<>()        -->>

            */

        Scanner input = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>(10);


        // You can add as many you want :)
        // This internally calls two string as well.
//        list.add(10);
//        list.add(34);
//        list.add(145);
//        list.add(10555);
//        list.add(10564);
//        list.add(1760);
//        list.add(1333378890);
//        list.add(12300);
//        list.add(1465430);
//        list.add(1545540);
//        list.add(125350);
//        list.add(16530);
//
//        System.out.println(list.contains(1760));  // It is true bcs list contains 1760 and if u will write another number which is not contains the list ... it will give me false  :)
//        System.out.println(list.contains(10000));   // See this term : it will give me false
//        System.out.println(list.set(0, 12));      // It will update oth index to 12 .
//        System.out.println(list.remove(2));  // Remove value from index 2
//        System.out.println(list);


        // Input :-

        for (int i = 0; i < 10; i++) {
            list.add(input.nextInt());
        }

        // get item at any index :-
        for (int i = 0; i < 10; i++) {
            System.out.println(list.get(i)); // pass index here, list[index] syntax will not work here
        }

        /* 1.)   You can directly print list
           2.)   Whenever u print complex object basically we will go in depth of two string as well in OOPS

         */
    }
}
