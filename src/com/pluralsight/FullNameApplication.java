package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter your name");

        System.out.print("First name: ");
        String firstName = scanner.nextLine().trim();


        System.out.print("Middle name: ");
        String middleName = scanner.nextLine().trim();

        System.out.print("Last name: ");
        String lastName = scanner.nextLine().trim();

        System.out.print("Suffix: ");
        String suffix = scanner.nextLine().trim();

        String fullName = firstName;

        if (middleName.length() > 0) {
            fullName = fullName + " " + middleName;
        }

        fullName = fullName + " " + lastName;

        if (suffix.length() > 0) {
            fullName = fullName + ", " + suffix;
        }
        System.out.println("Full name: " + fullName);

    }
}
