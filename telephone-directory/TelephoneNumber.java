public class TelephoneNumber implements Comparable<TelephoneNumber> {
    private final int countryCode;
    private final String localNumber;

    public TelephoneNumber(int countryCode, String localNumber) {
        this.countryCode = countryCode;
        this.localNumber = localNumber;
    }

    @Override
    public int compareTo(TelephoneNumber other) {
        int result = Integer.compare(countryCode, other.countryCode);
        if (result != 0) {
            return result;
        }
        return localNumber.compareTo(other.localNumber);
    }

    @Override
    public String toString() {
        return "+" + countryCode + " " + localNumber;
    }
}
