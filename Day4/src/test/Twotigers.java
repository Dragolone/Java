package test;

import java.util.Scanner;

public class Twotigers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the weight of the first tiger:\n");
        double a = sc.nextInt();
        System.out.println("Enter the weight of the second tiger:\n");
        double b = sc.nextInt();
        boolean c = (a == b) ? true : false;
        System.out.printf("The statement is %s that the weight of two tigers is same.", c);
    }
}
