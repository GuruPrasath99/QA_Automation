package tests;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

// Step 3: custom checked exception (extends Exception, so it is checked)
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class exceptionHandling {

    // Step 1: handle the exception inside the method
    public int divide(int a, int b) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero: " + e.getMessage());
        }
        return 0;
    }

    // Step 2: try-with-resources plus two catch blocks (child first, then parent)
    public void readFile() {
        try (BufferedReader br = new BufferedReader(new FileReader("testdata.txt"))) {
            System.out.println("First line: " + br.readLine());
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // Step 3: throw the custom exception (throws is required here because it is checked)
    public void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age " + age + " is below 18");
        }
        System.out.println("Age is valid");
    }

    // Step 4: finally runs even when try returns
    public int testFinally() {
        try {
            return 1;
        } finally {
            System.out.println("finally ran");
        }
    }

    public static void main(String[] args) {
        exceptionHandling ex = new exceptionHandling();

        System.out.println("Step 1 result: " + ex.divide(10, 0));

        ex.readFile();

        try {
            ex.validateAge(15);
        } catch (InvalidAgeException e) {
            System.out.println("Custom exception caught: " + e.getMessage());
        }

        System.out.println("Step 4 returned: " + ex.testFinally());
    }
}