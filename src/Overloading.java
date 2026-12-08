import java.util.Arrays;

public class Overloading {
    public static void main(String[] args) {
          fun(67);
          fun("Shivi");
         int ans =  sum(3,4,10);
        System.out.println(ans);

        demo(2,4);  // M if yha koi bhi value pass out na kru toh it will give an error , it's known as "Ambiguity" :)
        demo("Shivangi", "Shivi");
    }

    static void demo(int ...v){
        System.out.println(Arrays.toString(v));
    }

    static void demo(String ...v){
        System.out.println(Arrays.toString(v));
    }

    static int sum(int a, int b){
        return a+b;
    }
    static int sum(int a, int b, int c){
        return a+b+c;
    }

    static void fun(int a){
        System.out.println("First one: ");
        System.out.println(a);
    }

    static void fun(String name){
        System.out.println("Second one: ");
        System.out.println(name);
    }
}
