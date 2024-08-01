package test;

import java.util.Scanner;

public class date {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your fashion rate");
        int myfashion = sc.nextInt();
        System.out.println("enter your partner fashion rate");
        int mypartnerfashion = sc.nextInt();
        boolean result = (myfashion >= mypartnerfashion);
        System.out.println(result);



    }
}
