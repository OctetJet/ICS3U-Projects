import java.util.Scanner;
public class LearnMethods {

    // Global variables that can be used anywhere in the program
    static int NumberOfSides = 0;
    static double Pi = 3.14;

    public static void main (String[] args) {

        // Declares a new scanner
        Scanner myScanner = new Scanner(System.in);

        // Declares 2 new variable for 2 different slopes
        double slopeAB, slopeAny;

        // Declares 4 different variables for 4 different coordinates
        double x1, y1, x2, y2;

        // Starts a Do loop
        do {

            // Asks the user to input 4 different numbers to represent 4 different coordinates
            System.out.println("Please enter the coordinate of x1: ");
            x1 = myScanner.nextDouble();
            System.out.println("Please enter the coordinate of y1: ");
            y1 = myScanner.nextDouble();
            System.out.println("Please enter the coordinate of x2: ");
            x2 = myScanner.nextDouble();
            System.out.println("Please enter the coordinate of y1: ");
            y2 = myScanner.nextDouble();

            // Calls on the slope method
            slopeAny = slope(x1, y1, x2, y2);

            // Prints the slope and coordinates
            System.out.println("The slope of any line with coordinates: (" + x1 + ", " + y1 + "), (" + x2 + ", " + y2 + ") is = " + slopeAny);

            // Exit condition for the Do loop
        } while(x1 != 123);

        // Calls on the method and provides the coordinates
        slopeAB = slope(5, 10, 10, 5);

        // Prints the slope
        System.out.println("The slope value of the line AB with coordinates (5, 10) and (10, 5) is: " + slopeAB);
    }

    // Declares a new method
    public static double slope (double x1, double y1, double x2, double y2) {

        // Declares a new variable for slope that can only be used in the method
        double dslope;

        dslope = (double) (y2-y1)/(x2-x1);
        return dslope;
    }
}