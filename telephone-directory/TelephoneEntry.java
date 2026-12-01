public abstract class TelephoneEntry {
    private final Address address;
    private final TelephoneNumber telephoneNumber;

    public TelephoneEntry(Address address, TelephoneNumber telephoneNumber) {
        this.address = address;
        this.telephoneNumber = telephoneNumber;
    }

    public Address getAddress() {
        return address;
    }

    public TelephoneNumber getTelephoneNumber() {
        return telephoneNumber;
    }

    public abstract String description();
}
