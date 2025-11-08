package Task_02;
import java.util.Scanner;
public class Volume {
    private static Scanner scanner = new Scanner(System.in);
    private static VolumeCalculator calculator = null;
    public static void main(String[] args) {
        System.out.println("=== Volume Calculator System ===");
        System.out.println("Demonstrating Low Coupling and High Cohesion");
        boolean running = true;

        while (running) {
            showMainMenu();
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1": createBox(); break;
                    case "2": createCylinder(); break;
                    case "3": createSphere(); break;
                    case "4": switchShape(); break;
                    case "5": calculateVolume(); break;
                    case "6":
                        running = false;
                        System.out.println("Thank you for using Volume Calculator!");
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println();
        }

        scanner.close();
    }

    private static void showMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Create Box");
        System.out.println("2. Create Cylinder");
        System.out.println("3. Create Sphere");
        System.out.println("4. Switch Shape");
        System.out.println("5. Calculate Volume");
        System.out.println("6. Exit");

        if (calculator != null && calculator.getShape() != null) {
            System.out.println("\nCurrent Shape: " + calculator.getShape().getShapeName());
        }

        System.out.print("Choose option: ");
    }

    private static void createBox() {
        System.out.println("\n--- Create Box ---");

        int length = getPositiveInput("Enter length: ");
        int width = getPositiveInput("Enter width: ");
        int height = getPositiveInput("Enter height: ");

        VolumeCalculable box = ShapeFactory.createBox(length, width, height);
        calculator = new VolumeCalculator(box);

        System.out.println("✓ Box created successfully!");
        calculateVolume(); // Auto-calculate after creation
    }

    private static void createCylinder() {
        System.out.println("\n--- Create Cylinder ---");

        int radius = getPositiveInput("Enter radius: ");
        int height = getPositiveInput("Enter height: ");

        VolumeCalculable cylinder = ShapeFactory.createCylinder(radius, height);
        calculator = new VolumeCalculator(cylinder);

        System.out.println("✓ Cylinder created successfully!");
        calculateVolume(); // Auto-calculate after creation
    }

    private static void createSphere() {
        System.out.println("\n--- Create Sphere ---");

        int radius = getPositiveInput("Enter radius: ");

        VolumeCalculable sphere = ShapeFactory.createSphere(radius);
        calculator = new VolumeCalculator(sphere);

        System.out.println("✓ Sphere created successfully!");
        calculateVolume(); // Auto-calculate after creation
    }

    private static void switchShape() {
        if (calculator == null) {
            System.out.println("No shape created yet. Please create a shape first.");
            return;
        }

        System.out.println("\n--- Switch Shape ---");
        System.out.println("Current shape: " + calculator.getShape().getShapeName());
        System.out.println("1. Switch to Box");
        System.out.println("2. Switch to Cylinder");
        System.out.println("3. Switch to Sphere");
        System.out.print("Choose new shape: ");

        String choice = scanner.nextLine();

        try {
            switch (choice) {
                case "1":
                    switchToBox();
                    break;
                case "2":
                    switchToCylinder();
                    break;
                case "3":
                    switchToSphere();
                    break;
                default:
                    System.out.println("Invalid option. No changes made.");
            }
        } catch (Exception e) {
            System.out.println("Error switching shape: " + e.getMessage());
        }
    }

    private static void switchToBox() {
        int length = getPositiveInput("Enter length: ");
        int width = getPositiveInput("Enter width: ");
        int height = getPositiveInput("Enter height: ");

        VolumeCalculable newBox = ShapeFactory.createBox(length, width, height);
        calculator.setShape(newBox);
        System.out.println("✓ Switched to Box successfully!");
        calculateVolume();
    }

    private static void switchToCylinder() {
        int radius = getPositiveInput("Enter radius: ");
        int height = getPositiveInput("Enter height: ");

        VolumeCalculable newCylinder = ShapeFactory.createCylinder(radius, height);
        calculator.setShape(newCylinder);
        System.out.println("✓ Switched to Cylinder successfully!");
        calculateVolume();
    }

    private static void switchToSphere() {
        int radius = getPositiveInput("Enter radius: ");

        VolumeCalculable newSphere = ShapeFactory.createSphere(radius);
        calculator.setShape(newSphere);
        System.out.println("✓ Switched to Sphere successfully!");
        calculateVolume();
    }

    private static void calculateVolume() {
        if (calculator == null) {
            System.out.println("No shape created yet. Please create a shape first.");
            return;
        }

        calculator.displayVolume();

        VolumeCalculable currentShape = calculator.getShape();
        System.out.println("\nDemonstrating Low Coupling:");
        System.out.println(" - VolumeCalculator doesn't know the concrete shape type");
        System.out.println(" - It only depends on VolumeCalculable interface");
        System.out.println(" - We can easily add new shapes without changing VolumeCalculator");
    }

    private static int getPositiveInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                if (value > 0) {
                    return value;
                } else {
                    System.out.println("Please enter a positive number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}