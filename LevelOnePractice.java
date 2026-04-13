// Level 1 Practice Program
// This program demonstrates basic Java concepts

import java.util.Scanner;   // Importing Scanner for user input

public class LevelOnePractice {

    public static void main(String[] args) {

        // Creating Scanner object
        Scanner input = new Scanner(System.in);

        // Taking user input
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        System.out.print("Enter your height in meters: ");
        double height = input.nextDouble();

        System.out.print("Enter distance from City A to City B: ");
        double distanceFromAToB = input.nextDouble();

        System.out.print("Enter distance from City B to City C: ");
        double distanceFromBToC = input.nextDouble();

        // Arithmetic operation
        double totalDistance = distanceFromAToB + distanceFromBToC;

        // Operator precedence example
        double precedenceExample = 10 + 5 * 2;

        // Type conversion
        double ageInDouble = (double) age;

        // Displaying results
        System.out.println("\n----- OUTPUT -----");
        System.out.println("Name: " + name);
        System.out.println("Age (converted to double): " + ageInDouble);
        System.out.println("Height: " + height + " meters");
        System.out.println("Total Distance: " + totalDistance);
        System.out.println("Operator Precedence (10 + 5 * 2): " + precedenceExample);

        input.close();
    }
}