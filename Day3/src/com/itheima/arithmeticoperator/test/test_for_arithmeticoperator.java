package com.itheima.arithmeticoperator.test;

import java.util.Scanner;

public class test_for_arithmeticoperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Plz input a number with three-digit: ");
        int number = sc.nextInt();
        int Single_digit = number % 10;
        int Double_digit = number / 10 % 10;
        int Triple_digit = number / 100 % 10;
        System.out.println("Single digit:"+Single_digit);
        System.out.println("Double digit:"+Double_digit);
        System.out.println("Triple digit:"+Triple_digit);

    }
}
