package shop;

interface Observer {
    void update(String productName, double newPrice);
    String getName();
}