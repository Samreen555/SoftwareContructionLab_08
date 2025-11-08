package Task_03;

public class PersonData {
    private String name;
    private int age;
    private String mobileNumber;
    private String email;
    private String address;

    public PersonData(String name, int age, String mobileNumber) {
        this(name, age, mobileNumber, "", "");
    }

    public PersonData(String name, int age, String mobileNumber, String email, String address) {
        setName(name);
        setAge(age);
        setMobileNumber(mobileNumber);
        setEmail(email);
        setAddress(address);
    }

    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name.trim();
    }

    public int getAge() { return age; }
    public void setAge(int age) {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Age must be between 0 and 150");
        }
        this.age = age;
    }

    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String mobileNumber) {
        if (mobileNumber == null || !mobileNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException("Mobile number must be 10 digits");
        }
        this.mobileNumber = mobileNumber;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        this.email = email != null ? email : "";
    }

    public String getAddress() { return address; }
    public void setAddress(String address) {
        this.address = address != null ? address : "";
    }

    @Override
    public String toString() {
        return String.format("PersonData{name='%s', age=%d, mobile='%s', email='%s', address='%s'}",
                name, age, mobileNumber, email, address);
    }
}