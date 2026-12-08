
// How the things working internally in functions >> Let's look more about it :)


import java.util.Scanner;
public class Swap {

    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        // Swap number code - logic (This is a very simple logic to swap a numbers)
//
//        int temp = a;
//        a = b;
//        b = temp;

        // Now let's try to do this in function , it's very important topic in functions
        swap(a,b);
        System.out.println(a + " " + b);

        String name = "Shivangi";
        changeName(name);
        System.out.println(name);
    }

    static void changeName(String naam){  // naam is only available in this function we can't use it outside the scope , it should give me error so this is known as scoping. :)
        naam = "Shivi";                   // You can't modify String bcs Strings are like final classes so u can't modifying it :) // Scoping - You can't access it (naam = "Shivi") outside this function

    }

    // Why did not swap in this thing let's look at this >>
    static void swap(int a, int b){
        int temp = a;
        a = b;
        b = temp;
    }



}
