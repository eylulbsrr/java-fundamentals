public class Person extends TelephoneEntry {
    private final String firstName;
    private final String lastName;

    public Person(String firstName, String lastName,
                  Address address, TelephoneNumber telephoneNumber) {
        super(address, telephoneNumber);
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public String description() {
        return "Person: " + firstName + " " + lastName + ", address: " + getAddress();
    }
}
