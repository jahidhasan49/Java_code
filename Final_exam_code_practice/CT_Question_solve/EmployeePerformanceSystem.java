package Ct_2_question.EmployeeWorkingHoursException_2no;

import java.util.Scanner;

// Custom exception for invalid working hours (< 0 or > 240)
class InvalidWorkingHoursException extends Exception {
    public InvalidWorkingHoursException(String message) {
        super(message);
    }
}

public class EmployeePerformanceSystem {

    // Processes hours, uses multi-catch for JRE exceptions,
    // and propagates InvalidWorkingHoursException using 'throws'
    public static double calculateAverageHours(Scanner sc) throws InvalidWorkingHoursException {
        try {
            System.out.print("Enter total number of employees: ");
            int n = sc.nextInt();

            // JRE throws NegativeArraySizeException if n < 0
            int[] hours = new int[n];

            int totalHours = 0;

            // Intentionally looping up to n to demonstrate how ArrayIndexOutOfBoundsException
            // can occur if an extra read happens, or keeping bounds clean; here we read n items
            // and also show how out-of-bounds access is caught if triggered.
            for (int i = 0; i < n; i++) {
                System.out.print("Enter monthly working hours for employee " + (i + 1) + ": ");
                int h = sc.nextInt();

                // Custom exception condition: below 0 or exceeding 240
                if (h < 0) {
                    throw new InvalidWorkingHoursException(
                            "Invalid working hours (" + h + ") for employee " + (i + 1) + ": hours cannot be below 0."
                    );
                }
                if (h > 240) {
                    throw new InvalidWorkingHoursException(
                            "Invalid working hours (" + h + ") for employee " + (i + 1) + ": hours cannot exceed 240."
                    );
                }

                hours[i] = h;
                totalHours += h;
            }

            // If n == 0, dividing by n triggers ArithmeticException (/ by zero)
            return (double) totalHours / n;

        } catch (NegativeArraySizeException | ArrayIndexOutOfBoundsException | ArithmeticException e) {
            if (e instanceof NegativeArraySizeException) {
                System.out.println("JRE Error [Invalid Array Size]: Total number of employees cannot be negative.");
            } else if (e instanceof ArrayIndexOutOfBoundsException) {
                System.out.println("JRE Error [Invalid Array Indexing]: Attempted to access an invalid array index.");
            } else if (e instanceof ArithmeticException) {
                System.out.println("JRE Error [Division by Zero]: Cannot calculate average when employee count is 0.");
            }
            return -1.0; // Indicates average could not be computed due to JRE exception
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            double avg = calculateAverageHours(sc);
            if (avg >= 0) {
                System.out.printf("Average monthly working hours: %.2f%n", avg);
            }
        } catch (InvalidWorkingHoursException e) {
            System.out.println("Custom Exception Caught in main: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}