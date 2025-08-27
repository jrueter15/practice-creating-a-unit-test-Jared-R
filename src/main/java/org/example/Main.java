package org.example;
import java.util.Scanner;

public class Main {
    public static int yearsUntilHundred(int age){
        return 100 - age;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        int yearsUntilHundred = yearsUntilHundred(age);
        System.out.println("You have " + yearsUntilHundred + " years until you're 100 years old.");

    }
}