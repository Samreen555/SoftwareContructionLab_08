package Task_03;
public class ValidationService {

    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty() && name.matches("[a-zA-Z ]+");
    }

    public static boolean isValidAge(int age) {
        return age >= 0 && age <= 150;
    }

    public static boolean isValidMobileNumber(String mobileNumber) {
        return mobileNumber != null && mobileNumber.matches("\\d{10}");
    }

    public static boolean isValidEmail(String email) {
        return email == null || email.isEmpty() || email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    public static void validatePersonData(PersonData person) {
        if (person == null) {
            throw new IllegalArgumentException("Person data cannot be null");
        }

        if (!isValidName(person.getName())) {
            throw new IllegalArgumentException("Invalid name: " + person.getName());
        }

        if (!isValidAge(person.getAge())) {
            throw new IllegalArgumentException("Invalid age: " + person.getAge());
        }

        if (!isValidMobileNumber(person.getMobileNumber())) {
            throw new IllegalArgumentException("Invalid mobile number: " + person.getMobileNumber());
        }

        if (!isValidEmail(person.getEmail())) {
            throw new IllegalArgumentException("Invalid email: " + person.getEmail());
        }
    }
}