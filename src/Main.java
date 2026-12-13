
public class Main {

    public static void main(String[] args) {

        address address = new address("Москва", "Ленина");

        UserProfile user = new UserProfile("Иван", address);

        System.out.println("Исходный профиль:");
        System.out.println(user.getName());
        System.out.println(user.getaddress().getCity());
        System.out.println(user.getaddress().getStreet());

        address.setCity("Санкт-Петербург");
        address.setStreet("Невский");

        System.out.println("\nПосле изменения исходного адреса:");
        System.out.println(user.getaddress().getCity());
        System.out.println(user.getaddress().getStreet());

        address newAddress = user.getaddress();
        newAddress.setCity("Казань");

        System.out.println("\nПосле изменения полученной копии:");
        System.out.println(user.getaddress().getCity());
        System.out.println(user.getaddress().getStreet());
    }
}
