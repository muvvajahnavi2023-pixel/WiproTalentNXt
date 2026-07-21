public class UserRegistration {

    void registerUser(String username, String userCountry) throws InvalidCountryException {
        if (!userCountry.equalsIgnoreCase("India")) {
            throw new InvalidCountryException("User Outside India  cannot be registered");
        } else {
            System.out.println("User registration done successfully");
        }
    }

    public static void main(String[] args) {
        UserRegistration ur = new UserRegistration();

        // Example 1
        try {
            System.out.println("i/p: Mickey, US");
            ur.registerUser("Mickey", "US");
        } catch (InvalidCountryException e) {
            System.out.println("o/p: " + e.getMessage());
        }

        System.out.println();

        // Example 2
        try {
            System.out.println("i/p: Mini, India");
            ur.registerUser("Mini", "India");
        } catch (InvalidCountryException e) {
            System.out.println("o/p: " + e.getMessage());
        }
    }
}
