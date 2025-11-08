package Task_03;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class DataStorageService {
    private final List<PersonData> persons;

    public DataStorageService() {
        this.persons = new CopyOnWriteArrayList<>();
        initializeSampleData();
    }

    public void addPerson(PersonData person) {
        if (person != null) {
            ValidationService.validatePersonData(person);
            persons.add(person);
        }
    }

    public boolean removePerson(String name) {
        return persons.removeIf(person -> person.getName().equalsIgnoreCase(name));
    }

    public PersonData findPersonByName(String name) {
        return persons.stream()
                .filter(person -> person.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public List<PersonData> getAllPersons() {
        return new ArrayList<>(persons);
    }

    public List<PersonData> getPersonsByAgeRange(int minAge, int maxAge) {
        return persons.stream()
                .filter(person -> person.getAge() >= minAge && person.getAge() <= maxAge)
                .toList();
    }

    public int getPersonCount() {
        return persons.size();
    }

    public void clearAllData() {
        persons.clear();
    }

    private void initializeSampleData() {
        addPerson(new PersonData("John Smith", 25, "1234567890", "john@email.com", "123 Main St"));
        addPerson(new PersonData("Sarah Johnson", 30, "2345678901", "sarah@email.com", "456 Oak Ave"));
        addPerson(new PersonData("Mike Brown", 22, "3456789012", "", "789 Pine Rd"));
        addPerson(new PersonData("Emily Davis", 28, "4567890123", "emily@email.com", ""));
    }
}