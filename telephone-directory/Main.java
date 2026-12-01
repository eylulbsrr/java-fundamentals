public class Main {
    public static void main(String[] args) {
        TelephoneDirectory directory = new TelephoneDirectory();

        directory.add(new Person("John", "Smith",
                new Address("350 5th Ave", "New York, NY", "10118", "USA"),
                new TelephoneNumber(1, "2125550101")));

        directory.add(new Person("Emily", "Johnson",
                new Address("1600 Market St", "Philadelphia, PA", "19103", "USA"),
                new TelephoneNumber(1, "2155550142")));

        directory.add(new Person("Michael", "Brown",
                new Address("233 S Wacker Dr", "Chicago, IL", "60606", "USA"),
                new TelephoneNumber(1, "3125550177")));

        directory.add(new Company("Golden Gate Bakery LLC",
                new Address("500 Howard St", "San Francisco, CA", "94105", "USA"),
                new TelephoneNumber(1, "4155550123")));

        directory.add(new Company("Liberty Tech Inc.",
                new Address("1 Main St", "Boston, MA", "02142", "USA"),
                new TelephoneNumber(1, "6175550199")));

        System.out.println("=== Telephone directory ===");
        directory.display();
    }
}
