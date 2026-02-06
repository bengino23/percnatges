import java.util.Scanner;

/*
Module 3 In-Class Activity: METHODS PRACTICE
Program: Percentages.java
*/

class Percentages {

    // TODO 1: Create a method named computePercent
    public static void computePercent(double first, double second) {
        if (second == 0) {
            System.out.println("Cannot divide by zero.");
            return;
        }

        double percent = (first / second) * 100;
        System.out.printf("%.2f is %.2f percent of %.2f%n",
                first, percent, second);
    }

    static void main() {
        Scanner input = new Scanner(System.in);

        // TODO 2: Prompt and read two doubles
        System.out.print("Enter first number: ");
        double first = input.nextDouble();

        System.out.print("Enter second number:  ");
        double second = input.nextDouble();

        // TODO 3: Call computePercent(first, second)
        computePercent(first, second);

        // TODO 4: Call computePercent(second, first)
        computePercent(second, first);

        input.close();
    }
}
