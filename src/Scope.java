
// Scope - Scope basically means where we can access our variable


public class Scope {
    public static void main(String[] args) {


        // Example for scope :)
        int a = 10;        // You can access "a" in this function (or main function) only
        int b = 40;
        String name = "Shivangi";
        // Block Scoping -->
        {
           //int a = 56;   // already initialized outside the block in the same method hence you can't initialize the again // you can change the value but u can't initialize the same value again :)

            // but you can change the value definitely

            a = 30;  // reassign the original reference variable to some other value, bcs you did not create new object
            // If you want to create new one you should be initialized it again, so whatever you are doing with the original values:)
            System.out.println(a);

            int c = 76;  // Initializing
           // value initialize in this block, will remain in this block


//            String name1 = "Shivi";
//            System.out.println(name1);

            name = "Shivi";  // Updating
            System.out.println(name);
        }
      //  System.out.println(c);   // can't use outside the block
        System.out.println(a); // here original value change
        System.out.println(name);




        // Scoping in For loop >>
        for(int i = 0; i <= 4; i++){
            System.out.println(i);  // If I want to access "i" outside the for loop can i access it ?? - No I can't, This "i" only defined in the for loop
            int num = 44;
            a = 1000;
        }
        System.out.println(a);
    }

    /* NOTE -> 1. Whatever values are already defined in the Scope of the function of For loop or the block you can't initialize those again.
      2. Anything outside you can use inside but anything you can initialize(It means defining the new values like int a = 34, int b = 45 or int a1 = 50 or whatever)
      inside You can't access or use it outside

      3. Anything that is initialized inside the block also initialize outside the block, but you can't use it outside :)

     */

    static void random(){   // This function does not know that "a" is existing in some other function.
        int num = 23;
        System.out.println(num);
    }
}
