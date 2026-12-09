package com.studentresult;

import java.util.Scanner;

public class StudentResult {

    public static int calculateTotal(int[] marks) {

        int total = 0;

        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }

        return total;
    }

    public static double calculatePercentage(int total) {
        return total / 5.0;
    }

    public static boolean checkResult(int[] marks) {

        for (int i = 0; i < marks.length; i++) {

            if (marks[i] < 35) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] subjects = {
            "English", "Java", "Python", "Maths", "Computer"
        };

        int[] marks = new int[5];

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter " + subjects[i] + " Marks: ");
            marks[i] = sc.nextInt();
        }

        int total = calculateTotal(marks);

        double percentage = calculatePercentage(total);

        boolean result = checkResult(marks);

        System.out.println("\n===== STUDENT RESULT =====");

        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNo);

        for (int i = 0; i < 5; i++) {
            System.out.println(subjects[i] + ": " + marks[i]);
        }

        System.out.println("Total: " + total + "/500");
        System.out.println("Percentage: " + percentage + "%");

        if (result) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }

        sc.close();
    }
}