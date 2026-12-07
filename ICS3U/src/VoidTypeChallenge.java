/**
 * Author: Lucas Wang
 * Date: Dec 6, 2026
 * File Name: VoidTypeChallenge
 * Description: the answer to the Void Type Method Challenge
 */

import java.util.Scanner;
public class VoidTypeChallenge {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Please enter the height of the triangle: ");
        int height = myScanner.nextInt();
        for (int i = 1; i <= height; i++) {
            drawBar(i);
        }
    }
    public static void drawBar(int length) {
        for (int i = 0; i < length; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
}