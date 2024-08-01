package test;

import java.util.Scanner;

public class Maxheight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the height of the first Buddhist monk:");
        double height1 = sc.nextDouble();
        System.out.println("Enter the height of the second Buddhist monk:");
        double height2 = sc.nextDouble();
        System.out.println("Enter the height of the third Buddhist monk:");
        double height3 = sc.nextDouble();
        double a1 = (height1 > height2) ? height1 : height2;
        double a2 = (a1 > height3) ? a1 : height3;
        System.out.printf("The max height is %.0f%n", a2);


    }
}
