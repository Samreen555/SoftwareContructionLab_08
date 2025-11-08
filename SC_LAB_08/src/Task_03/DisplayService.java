package Task_03;

import java.util.List;

public class DisplayService {

    public void displayPersonInfo(PersonData person) {
        if (person == null) {
            System.out.println("No person data to display");
            return;
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.println("PERSON INFORMATION");
        System.out.println("=".repeat(50));
        System.out.printf("%-15s: %s\n", "Name", person.getName());
        System.out.printf("%-15s: %d years\n", "Age", person.getAge());
        System.out.printf("%-15s: %s\n", "Mobile", formatMobileNumber(person.getMobileNumber()));

        if (!person.getEmail().isEmpty()) {
            System.out.printf("%-15s: %s\n", "Email", person.getEmail());
        }

        if (!person.getAddress().isEmpty()) {
            System.out.printf("%-15s: %s\n", "Address", person.getAddress());
        }
        System.out.println("=".repeat(50));
    }

    public void displayPersonCompact(PersonData person) {
        if (person == null) return;

        System.out.printf("%-20s | %-3d | %-10s | %s\n",
                person.getName(),
                person.getAge(),
                formatMobileNumber(person.getMobileNumber()),
                person.getEmail().isEmpty() ? "No Email" : person.getEmail());
    }

    public void displayAllPersons(List<PersonData> persons) {
        if (persons == null || persons.isEmpty()) {
            System.out.println("No persons to display");
            return;
        }

        System.out.println("\n" + "=".repeat(80));
        System.out.printf("%-20s | %-3s | %-12s | %s\n", "NAME", "AGE", "MOBILE", "EMAIL");
        System.out.println("=".repeat(80));

        for (PersonData person : persons) {
            displayPersonCompact(person);
        }

        System.out.println("=".repeat(80));
        System.out.println("Total persons: " + persons.size());
    }

    public void displayHeader(String title) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println(title.toUpperCase());
        System.out.println("=".repeat(60));
    }

    private String formatMobileNumber(String mobile) {
        if (mobile == null || mobile.length() != 10) return mobile;
        return mobile.replaceFirst("(\\d{3})(\\d{3})(\\d{4})", "($1) $2-$3");
    }
}