package trigonometrylab5;

import java.util.Scanner;

public class MathApp {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean keepRunning = true;

        System.out.println("Welcome to the Math App (TrigonometryLab5)!");

        // Main application loop
        do {
            // 1. Display Menu
            System.out.println("\n=== Math App Menu ===");
            System.out.println("1. Addition of two numbers");
            System.out.println("2. Subtraction of two numbers");
            System.out.println("3. Multiplication of two numbers");
            System.out.println("4. Division of two numbers");
            System.out.println("5. Factorial of a number");
            System.out.println("6. Power (x^y)");
            System.out.println("7. Sum of numbers 1 to N");
            System.out.println("8. Check if a number is prime");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = -1;
            // Input validation for menu choice to prevent crashes on non-integer input
            if (input.hasNextInt()) {
                choice = input.nextInt();
            } else {
                System.out.println("Invalid input. Please enter a number.");
                input.next(); // Consume invalid input
                continue; // Restart (loop)
            }

            // 2. Handle Choice
            if (choice == 0) {
                keepRunning = false;
                System.out.println("Thank you for using the Math App. Goodbye!");
                break; 
            }

            switch (choice) {
                case 1: // addition
                    System.out.print("Enter first number: ");
                    double add1 = input.nextDouble();
                    System.out.print("Enter second number: ");
                    double add2 = input.nextDouble();
                    System.out.println("Result: " + (add1 + add2));
                    break;

                case 2: // subtraction
                    System.out.print("Enter first number: ");
                    double sub1 = input.nextDouble();
                    System.out.print("Enter second number: ");
                    double sub2 = input.nextDouble();
                    System.out.println("Result: " + (sub1 - sub2));
                    break;

                case 3: // multiplication
                    System.out.print("Enter first number: ");
                    double mult1 = input.nextDouble();
                    System.out.print("Enter second number: ");
                    double mult2 = input.nextDouble();
                    System.out.println("Result: " + (mult1 * mult2));
                    break;

                case 4: // division
                    System.out.print("Enter numerator: ");
                    double num = input.nextDouble();
                    System.out.print("Enter denominator: ");
                    double den = input.nextDouble();
                    if (den == 0) {
                        System.out.println("Error: Cannot divide by zero.");
                    } else {
                        System.out.println("Result: " + (num / den));
                    }
                    break;

                case 5: // factorial
                    System.out.print("Enter a non-negative integer: ");
                    int factNum = input.nextInt();
                    if (factNum < 0) {
                        System.out.println("Error: Factorial is undefined for negative numbers.");
                    } else {
                        long factorial = 1;
                        for (int i = 1; i <= factNum; i++) {
                            factorial *= i;
                        }
                        System.out.println("Result: " + factorial);
                    }
                    break;

                case 6: // power
                    System.out.print("Enter base (x): ");
                    double base = input.nextDouble();
                    System.out.print("Enter exponent (y): ");
                    double exponent = input.nextDouble();
                    System.out.println("Result: " + Math.pow(base, exponent));
                    break;

                case 7: // sum 1 to N
                    System.out.print("Enter a positive integer N: ");
                    int n = input.nextInt();
                    if (n < 1) {
                        System.out.println("Error: Please enter a positive integer greater than 0.");
                    } else {
                        int sum = 0;
                        for (int i = 1; i <= n; i++) {
                            sum += i;
                        }
                        System.out.println("Result (Sum 1 to " + n + "): " + sum);
                    }
                    break;

                case 8: // prime checker
                    System.out.print("Enter an integer to check: ");
                    int primeCandidate = input.nextInt();
                    boolean isPrime = true;

                    if (primeCandidate <= 1) {
                        isPrime = false;
                    } else {
                        for (int i = 2; i <= Math.sqrt(primeCandidate); i++) {
                            if (primeCandidate % i == 0) {
                                isPrime = false;
                                break;
                            }
                        }
                    }

                    if (isPrime) {
                        System.out.println("Result: " + primeCandidate + " is a Prime number.");
                    } else {
                        System.out.println("Result: " + primeCandidate + " is NOT a Prime number.");
                    }
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-8 or 0 to exit.");
            }

            // 3. ask to continue
            // only ask if the user didn't just choose Exit (0) - handled by break above
            if (keepRunning) {
                System.out.println(); // spacer
                System.out.print("Do you want to perform another computation? (yes/no): ");
                String response = input.next();

                // Check if response starts with 'n' or 'N' (e.g., "no", "No", "N")
                if (response.equalsIgnoreCase("no") || response.equalsIgnoreCase("n")) {
                    keepRunning = false;
                    System.out.println("Thank you for using the Math App. Goodbye!");
                }
            }

        } while (keepRunning);
        
        input.close();
    }
}


/*
notes:

at first wala ko kasabot unsaon nako pagsugod ni kay daghan kaayog iprocess HAHAHAA. 
Pero seeing that it actually works is very satisfying especially the loop part na mu 
register shag usab kung example, 10 imong iinput, muingon shag invalid daw and would
you like to start again chuchu. very nice

*/