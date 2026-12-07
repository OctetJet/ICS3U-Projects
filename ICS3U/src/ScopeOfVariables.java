// The scope of a variable is the part of the program over which the variable can be accessed or referenced
// Constant variables are ones that have unchanging values
// - to declare a constant variable you must use final in front of the declaration
// - can be declared anywhere in the program, but it will be local to that area
// Ex. final double Pi = 3.14159

public class ScopeOfVariables {
    // Global Variables
    // - can be accessed anywhere in the class
    // Ex. numberOfSides, PI
    static int numberOfSides = 0;
    static double PI = 3.1415926;

    public static void main(String[] args) {
        // Local Variables
        // - local to main, the variables are only accessible in main
        // Ex. word, num2
        int num = 2;
        double nums = 4.24;
        String word = "cat";
        double num2 = method(num, nums);
        System.out.println(num2);


        // Block Variables
        for (int i = 0; i < num; i++) {
            // Block variables
            // - only accessible in this block of code
            // Ex. i
            num += i;
        }
    }

    public static double method (int num, double nums) {
        // Local Variables
        // - only accessible in the method
        // Ex. two
        double two;
        two = Math.round(num+nums);
        return two;
    }
}
