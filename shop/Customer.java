package shop;

public class Customer implements Observer {
    private final String name;

    public Customer(String name) {
        this.name = name;
    }

    @Override
    public void update(String productName, double newPrice) {
        System.out.println("Клієнт " + name + " отримав сповіщення: \"" +
                productName + "\" тепер коштує " + newPrice + " грн!");
    }

    @Override
    public String getName() {
        return name;
    }
}
