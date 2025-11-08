package Task_03;

import java.util.Scanner;

public class InputService {
    private final Scanner scanner;

    public InputService() {
        this.scanner = new Scanner(System.in);
    }

    public String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public int getPositiveIntInput(String prompt) {
        while (true) {
            int value = getIntInput(prompt);
            if (value >= 0) {
                return value;
            }
            System.out.println("Please enter a positive number.");
        }
    }

    public int getAgeInput(String prompt) {
        while (true) {
            int age = getPositiveIntInput(prompt);
            if (ValidationService.isValidAge(age)) {
                return age;
            }
            System.out.println("Please enter a valid age (0-150).");
        }
    }

    public String getMobileInput(String prompt) {
        while (true) {
            String mobile = getStringInput(prompt);
            if (ValidationService.isValidMobileNumber(mobile)) {
                return mobile;
            }
            System.out.println("Please enter a valid 10-digit mobile number.");
        }
    }

    public String getNameInput(String prompt) {
        while (true) {
            String name = getStringInput(prompt);
            if (ValidationService.isValidName(name)) {
                return name;
            }
            System.out.println("Please enter a valid name (letters and spaces only).");
        }
    }

    public void close() {
        scanner.close();
    }
}