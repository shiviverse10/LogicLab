// This is the example how to pass value in

public class PassingEg {
    public static void main(String[] args) {   // This name which is used in main class is different from thw=e name which is used in function call or method >>
        String name = "Shivangi";
        greet(name);
    }

    static void greet(String naam){
        System.out.println(naam);
    }
}
