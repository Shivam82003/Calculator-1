import java.util.Scanner;

public class CalculatorMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();
        int choice;

        do {
            // Menu
            System.out.println("\n===  Menu of the Calculator ===");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Select Menu for an operation (1-5): ");
            choice = scanner.nextInt();

            double num1, num2, result;

            switch (choice) {
                case 1:
                    System.out.print("Enter first number: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = scanner.nextDouble();
                    result = calculator.add(num1, num2);
                    System.out.println("Result of addition: " + result);
                    break;

                case 2:
                    System.out.print("Enter first number: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = scanner.nextDouble();
                    result = calculator.subtract(num1, num2);
                    System.out.println("Result of subtraction: " + result);
                    break;

                case 3:
                    System.out.print("Enter first number: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = scanner.nextDouble();
                    result = calculator.multiply(num1, num2);
                    System.out.println("Result of multiplication: " + result);
                    break;

                case 4:
                    System.out.print("Enter first number: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = scanner.nextDouble();
                    result = calculator.divide(num1, num2);
                    System.out.println("Result of division: " + result);
                    break;

                case 5:
                    System.out.println("You select the Exit Menu from the calculator");
                    break;

                default:
                    System.out.println("You Chose the wrong menu option , please try again for calcuation.");
            }

        } while (choice != 5);

        scanner.close();
    }
}

