
public final class UserProfile {

    private final String name;
    private final address address;

    public UserProfile(String name, address address) {
        this.name = name;
        this.address = new address(
                address.getCity(),
                address.getStreet()
        );
    }

    public String getName() {
        return name;
    }

    public address getaddress() {
        return new address(
                address.getCity(),
                address.getStreet()
        );
    }
}

