/**
 * Author: Lucas Wang
 * Date: Dec 6, 2026
 * File Name: ReturnTypeMethods2
 * Description: part c of the return type methods exercises
 */

import java.util.Scanner;
public class ReturnTypeMethods2 {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        // Part C
        // Question 1
        // 1. ask the user to enter a number
        // 2. store the number in an int variable
        // 3. use the Math.sqrt method to take the square root of the number
        // 4. print the square root of the number
        System.out.println("Please enter a number: ");
        int num = myScanner.nextInt();
        double num2 = Math.sqrt(num);
        System.out.println("The square root of the number is " + num2);
        System.out.println();

        // Question 2
        // 1. ask the user to input the number of cm
        // 2. store the number is a double variable
        // 3. call upon the convertCmToIn method
        // 4. print the number of inches rounded to a whole number
        double cm, in;
        System.out.println("Please enter the value of cm: ");
        cm = myScanner.nextDouble();
        in = ReturnTypeMethods.convertCmToIn(cm);
        System.out.println("The number of inches in those centimeters is: " + Math.round(in));
        System.out.println();

        // Question 3
        // 1. ask the user how many lines they would like to test
        // 2. use that number in a for loop
        // 3. put the following into the for loop
        // 4. ask the user for the coordinates of each point
        // 5. store the variables in double variables
        // 6. take the points for the first line segment and use the slope method
        // 7. store the slope into another double variable
        // 8. take the points for the second like segment and use the slope method
        // 9. store the slope into another double variable
        // 10. check if the 2 slopes are the same
        // 11. if the slope is the same the lines are parallel
        System.out.println("How many times do you want to test: ");
        int test3 = myScanner.nextInt();
        for (int i = 0; i < test3; i++) {
            System.out.println("Please enter the coordinate of x1: ");
            double x1 = myScanner.nextDouble();
            System.out.println("Please enter the coordinate of y1: ");
            double y1 = myScanner.nextDouble();
            System.out.println("Please enter the coordinate of x2: ");
            double x2 = myScanner.nextDouble();
            System.out.println("Please enter the coordinate of y2: ");
            double y2 = myScanner.nextDouble();
            System.out.println();

            System.out.println("Please enter the coordinate of x3: ");
            double x3 = myScanner.nextDouble();
            System.out.println("Please enter the coordinate of y3: ");
            double y3 = myScanner.nextDouble();
            System.out.println("Please enter the coordinate of x4: ");
            double x4 = myScanner.nextDouble();
            System.out.println("Please enter the coordinate of y4: ");
            double y4 = myScanner.nextDouble();
            System.out.println();

            double slopeAB = ReturnTypeMethods.slope(x1, y1, x2, y2);
            double slopeCD = ReturnTypeMethods.slope(x3, y3, x4, y4);
            if (slopeAB == slopeCD) {
                System.out.println("The 2 lines are parallel");
            } else {
                System.out.println("The lines are not parallel");
            }
            System.out.println();
        }

        // Question 4
        // 1. ask the user how many lines they would like to test
        // 2. use that number in a for loop
        // 3. put the following into the for loop
        // 4. ask the user for the numbers of 2 coordinates
        // 5. store the numbers in double variables
        // 6. call upon the method for x coordinate of the midpoint
        // 7. call upon the method for the y coordinate of the midpoint
        // 8. print the coordinate of the midpoint
        System.out.println("How many lines would you like to test: ");
        int test2 = myScanner.nextInt();
        for (int i = 0; i < test2; i++) {
            System.out.println("Please enter the coordinate of x5: ");
            double x5 = myScanner.nextDouble();
            System.out.println("Please enter the coordinate of y5: ");
            double y5 = myScanner.nextDouble();
            System.out.println("Please enter the coordinate of x6: ");
            double x6 = myScanner.nextDouble();
            System.out.println("Please enter the coordinate of y5: ");
            double y6 = myScanner.nextDouble();
            System.out.println();
            double midx = ReturnTypeMethods.midx(x5, x6);
            double midy = ReturnTypeMethods.midy(y5, y6);
            System.out.println("The midpoint between point (" + x5 + ", " + y5 + ") and point (" + x6 + ", " + y6 + ") is = (" + midx + ", " + midy + ")");
            System.out.println();
        }

        // Question 5
        // 1. ask the user how many triangles they would like to test
        // 2. use that number in a for loop
        // 3. put the following into the for loop
        // 4. ask the user to input the length of the sides of the triangle
        // 5. store the lengths in double variables
        // 6. call upon the areaTri method
        // 7. print the area of the triangle
        System.out.println("How many triangles would you like to test: ");
        int test = myScanner.nextInt();
        for (int i = 0; i < test; i++) {
            System.out.println("Please enter side a of the triangle: ");
            double a = myScanner.nextDouble();
            System.out.println("Please enter side b of the triangle");
            double b = myScanner.nextDouble();
            System.out.println("Please enter side c of the triangle");
            double c = myScanner.nextDouble();
            double area = areaTri(a, b, c);
            area = Math.round(area);
            System.out.println("The area of a triangle is " + area);
            System.out.println();
        }

        // Question 6
        // 1. ask the user how many triangles they would like to test
        // 2. use that number in a for loop
        // 3. put the following into the for loop
        // 4. ask the user for all the coordinates of the points of the triangle
        // 5. store the coordinates in double variables
        // 6. check if any of the y coordinates equal each other
        // 7. if they do then the triangle is a right angle triangle
        // 8. if not it is not a right angle triangle
        System.out.println("How many triangles would you like to test: ");
        int test4 = myScanner.nextInt();
        for (int i = 0; i < test4; i++) {
            System.out.println("Please enter the coordinate of x1: ");
            double tx1 = myScanner.nextDouble();
            System.out.println("Please enter the coordinate of y1: ");
            double ty1 = myScanner.nextDouble();

            System.out.println("Please enter the coordinate of x2: ");
            double tx2 = myScanner.nextDouble();
            System.out.println("Please enter the coordinate of y2");
            double ty2 = myScanner.nextDouble();

            System.out.println("Please enter the coordinate of x3: ");
            double tx3 = myScanner.nextDouble();
            System.out.println("Please enter the coordinate of y3: ");
            double ty3 = myScanner.nextDouble();

            double a = distanceSquared(tx1, tx2, ty1 ,ty2);
            double b = distanceSquared(tx2, tx3, ty2, ty3);
            double c = distanceSquared(tx1, tx3, ty1, ty3);


            if (a + b == c || b + c == a || a + c == b) {
                System.out.println("The triangle is a right angle triangle");
            }
            else {
                System.out.println("The triangle is not a right angle triangle");
            }
            System.out.println();
        }
    }

    private static double areaTri(double a, double b, double c) {
        double s, s2, A;
        s = (a + b + c) / 2;
        s2 = s * (s - a) * (s - b) * (s - c);
        A = Math.sqrt(s2);
        return A;
    }

    public static double distanceSquared(double x1, double x2, double y1, double y2) {
        double d;
        d = ((x2 - x1) * (x2 - x1)) + ((y2 - y1) * (y2 - y1));
        return d;
    }
}