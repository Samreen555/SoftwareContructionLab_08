package Task_03;
import java.util.List;
public class PersonManager {
    private final DataStorageService storageService;
    private final DisplayService displayService;
    private final InputService inputService;
    public PersonManager() {
        this.storageService = new DataStorageService();
        this.displayService = new DisplayService();
        this.inputService = new InputService();
    }
    public void start() {
        System.out.println("=== PERSON MANAGEMENT SYSTEM ===");
        System.out.println("Demonstrating High Cohesion Design Pattern");
        boolean running = true;
        while (running) {
            displayMainMenu();
            String choice = inputService.getStringInput("Choose option: ");
            try {
                switch (choice) {
                    case "1": addNewPerson(); break;
                    case "2": viewAllPersons(); break;
                    case "3": searchPerson(); break;
                    case "4": filterByAge(); break;
                    case "5": removePerson(); break;
                    case "6": viewPersonDetails(); break;
                    case "7": displayStatistics(); break;
                    case "8":
                        running = false;
                        System.out.println("Thank you for using Person Management System!");
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println();
        }

        inputService.close();
    }

    private void displayMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Add New Person");
        System.out.println("2. View All Persons");
        System.out.println("3. Search Person");
        System.out.println("4. Filter by Age");
        System.out.println("5. Remove Person");
        System.out.println("6. View Person Details");
        System.out.println("7. Display Statistics");
        System.out.println("8. Exit");
        System.out.println("Current database size: " + storageService.getPersonCount() + " persons");
    }

    private void addNewPerson() {
        displayService.displayHeader("Add New Person");

        String name = inputService.getNameInput("Enter name: ");
        int age = inputService.getAgeInput("Enter age: ");
        String mobile = inputService.getMobileInput("Enter mobile number: ");
        String email = inputService.getStringInput("Enter email (optional): ");
        String address = inputService.getStringInput("Enter address (optional): ");

        PersonData newPerson = new PersonData(name, age, mobile, email, address);
        storageService.addPerson(newPerson);

        System.out.println("✓ Person added successfully!");
        displayService.displayPersonInfo(newPerson);
    }

    private void viewAllPersons() {
        List<PersonData> allPersons = storageService.getAllPersons();
        displayService.displayAllPersons(allPersons);
    }

    private void searchPerson() {
        String name = inputService.getStringInput("Enter name to search: ");
        PersonData person = storageService.findPersonByName(name);

        if (person != null) {
            displayService.displayPersonInfo(person);
        } else {
            System.out.println("Person not found: " + name);
        }
    }

    private void filterByAge() {
        System.out.println("\n--- Filter by Age Range ---");
        int minAge = inputService.getAgeInput("Enter minimum age: ");
        int maxAge = inputService.getAgeInput("Enter maximum age: ");

        if (minAge > maxAge) {
            System.out.println("Minimum age cannot be greater than maximum age.");
            return;
        }

        List<PersonData> filteredPersons = storageService.getPersonsByAgeRange(minAge, maxAge);
        displayService.displayHeader("Persons aged " + minAge + " to " + maxAge);
        displayService.displayAllPersons(filteredPersons);
    }

    private void removePerson() {
        String name = inputService.getStringInput("Enter name to remove: ");

        if (storageService.removePerson(name)) {
            System.out.println("✓ Person removed successfully: " + name);
        } else {
            System.out.println("Person not found: " + name);
        }
    }

    private void viewPersonDetails() {
        List<PersonData> allPersons = storageService.getAllPersons();
        if (allPersons.isEmpty()) {
            System.out.println("No persons in database.");
            return;
        }

        // Display compact list first
        displayService.displayAllPersons(allPersons);

        int index = inputService.getIntInput("Enter person number to view details: ");
        if (index >= 0 && index < allPersons.size()) {
            displayService.displayPersonInfo(allPersons.get(index));
        } else {
            System.out.println("Invalid person number.");
        }
    }

    private void displayStatistics() {
        List<PersonData> allPersons = storageService.getAllPersons();
        displayService.displayHeader("System Statistics");

        System.out.println("Total Persons: " + allPersons.size());

        if (!allPersons.isEmpty()) {
            double averageAge = allPersons.stream()
                    .mapToInt(PersonData::getAge)
                    .average()
                    .orElse(0);

            int minAge = allPersons.stream()
                    .mapToInt(PersonData::getAge)
                    .min()
                    .orElse(0);

            int maxAge = allPersons.stream()
                    .mapToInt(PersonData::getAge)
                    .max()
                    .orElse(0);

            long withEmail = allPersons.stream()
                    .filter(person -> !person.getEmail().isEmpty())
                    .count();

            System.out.printf("Age Statistics:\n");
            System.out.printf("  Average Age: %.1f years\n", averageAge);
            System.out.printf("  Minimum Age: %d years\n", minAge);
            System.out.printf("  Maximum Age: %d years\n", maxAge);
            System.out.printf("Persons with Email: %d/%d (%.1f%%)\n",
                    withEmail, allPersons.size(), (withEmail * 100.0 / allPersons.size()));
        }
    }

    // Main method
    public static void main(String[] args) {
        PersonManager manager = new PersonManager();
        manager.start();
    }
}