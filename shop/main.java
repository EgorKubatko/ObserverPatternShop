package shop;

class Main {
    public static void main(String[] args) {
        // Створюємо товар
        Product laptop = new Product("Ноутбук Dell XPS", 45000.0);

        // Створюємо клієнтів
        Customer oleg = new Customer("Олег");
        Customer maria = new Customer("Марія");
        Customer ivan = new Customer("Іван");

        // Підписуємо їх на сповіщення
        laptop.registerObserver(oleg);
        laptop.registerObserver(maria);
        laptop.registerObserver(ivan);

        System.out.println("\n--- Зміна ціни ---");
        laptop.setPrice(42999.99);

        System.out.println("\n--- Марія відписується ---");
        laptop.removeObserver(maria);

        System.out.println("\n--- Знову знижка! ---");
        laptop.setPrice(40999.0);
    }
}
