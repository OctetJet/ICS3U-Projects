/**
 * Author: Lucas Wang
 * Date: Nov 30, 2026
 * File Name: TemperatureCalc
 * Description: A simple temperature calculator that converts Fahrenheit to Celsius
 */

import java.util.Scanner;
public class TemperatureCalc {
    public static void main (String[] args) {
        // Declares new variables for Fahrenheit and Celsius
        double f, c;

        // Creates a new Scanner
        Scanner myScanner = new Scanner(System.in);

        // Asks the user to input degrees in Fahrenheit
        System.out.println("Please enter degrees in Fahrenheit: ");

        // Takes in the user input as a double
        f = myScanner.nextDouble();

        // Calls on a method to convert Fahrenheit to Celsius
        c = convertFtoC(f);

        // Prints the result in a nice format
        System.out.println("The given temperature in Fahrenheit "+ f + "  converted to Degrees Celsius is: " + c);
    }

    // Creates a new method
    public static double convertFtoC(double Fahrenheit) {

        // Declares a new variable that is only accessible in this method
        double Celsius;

        // Does the conversion to Celsius
        Celsius = (Fahrenheit - 32.0) * (5.0/9.0);

        // Exits the method and sends the value to where it ws called
        return Celsius;
    }
}