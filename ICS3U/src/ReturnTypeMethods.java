/**
 * Author: Lucas Wang
 * Date: Dec 3, 2026
 * File Name: ReturnTypeMethods
 * Description: Parts A and B of the methods exercises
 */

import java.util.Scanner;
public class ReturnTypeMethods {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        // Part A
        // Question 1
        double cm, in;
        System.out.println("Please enter the value of cm: ");
        cm = myScanner.nextDouble();
        in = convertCmToIn(cm);
        System.out.println("The number of inches in those centimeters is: " + Math.round(in));
        System.out.println();

        // Question 2
        double pounds, kg;
        System.out.println("Please enter the value for pounds: ");
        pounds = myScanner.nextDouble();
        kg = convertPoundsToKg(pounds);
        System.out.println("The number of kilograms in that number of pounds is: ");
        System.out.println();

        // Question 3
        double km, miles;
        System.out.println("Please enter the number of Km: ");
        km = myScanner.nextDouble();
        miles = convertKmToM(km);
        System.out.println("The number of miles in that number of kilometers is: " + miles);
        System.out.println();

        // Part B
        // Question 4
        double slopeAny, distance, midx, midy;
        double x1, y1, x2, y2;
        System.out.println("Please enter the coordinate of x1: ");
        x1 = myScanner.nextDouble();
        System.out.println("Please enter the coordinate of y1: ");
        y1 = myScanner.nextDouble();
        System.out.println("Please enter the coordinate of x2: ");
        x2 = myScanner.nextDouble();
        System.out.println("Please enter the coordinate of y2: ");
        y2 = myScanner.nextDouble();
        slopeAny = slope(x1, y1, x2, y2);
        System.out.println("The slope of any line with coordinates: (" + x1 + ", " + y1 + "), (" + x2 + ", " + y2 + ") is = " + slopeAny);

        distance = distance(x1, x2, y1, y2);
        System.out.println("The distance between point (" + x1 + ", " + y1 +") and point (" + x2 + ", " + y2 + ") is = " + distance);

        midx = midx(x1, x2);
        midy = midy(y1, y2);
        System.out.println("The midpoint between point (" + x1 + ", " + y1 +") and point (" + x2 + ", " + y2 + ") is = (" + midx + ", " + midy + ")");
    }
    // Question 1
    public static double convertCmToIn (double Cm) {
        double Inches;
        Inches = Cm / 2.54;
        return Inches;
    }

    // Question 2
    public static double convertPoundsToKg (double p) {
        double KG;
        KG = p / 2.2;
        return KG;
    }

    // Question 3
    public static double convertKmToM (double KM) {
        double M;
        M = KM / 0.62;
        return M;
    }

    // Question 4
    public static double slope (double x1, double y1, double x2, double y2) {
        return LearnMethods.slope(x1, y1, x2, y2);
    }

    public static double distance(double x1, double x2, double y1, double y2) {
        double d;
        d = Math.sqrt(((x2 - x1) * (x2 - x1)) + ((y2 - y1) * (y2 - y1)));
        return d;
    }

    public static double midx(double x1, double x2) {
        double midx;
        midx = ((x1 + x2) / 2);
        return midx;
    }

    public static double midy(double y1, double y2) {
        double midy;
        midy = ((y1 + y2) / 2);
        return midy;
    }
}
