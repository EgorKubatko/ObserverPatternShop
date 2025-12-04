package shop;

import java.util.ArrayList;
import java.util.List;

public class Product implements Subject {
    private final String name;
    private double price;
    private final List<Observer> observers;

    public Product(String name, double initialPrice) {
        this.name = name;
        this.price = initialPrice;
        this.observers = new ArrayList<>();
    }

    public void setPrice(double newPrice) {
        if (this.price != newPrice) {
            this.price = newPrice;
            System.out.println("Ціна товару \"" + name + "\" змінена на " + newPrice + " грн.");
            notifyObservers();
        }
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public void registerObserver(Observer o) {
        if (!observers.contains(o)) {
            observers.add(o);
            System.out.println(o.getName() + " підписався на сповіщення про \"" + name + "\"");
        }
    }

    @Override
    public void removeObserver(Observer o) {
        if (observers.remove(o)) {
            System.out.println(o.getName() + " відписався від сповіщень про \"" + name + "\"");
        }
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(name, price);
        }
    }
}
