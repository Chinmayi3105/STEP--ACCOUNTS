import java.util.Scanner;

public class Level1Problem1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int square = number * number;

        System.out.println("Square is: " + square);

        input.close();
    }
}