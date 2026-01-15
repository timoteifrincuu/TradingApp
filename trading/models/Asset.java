package trading.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import trading.observer.Observer; 

public abstract class Asset {
    private String symbol;
    private double price;
    
    private List<Observer> observers = new ArrayList<>();

    public Asset(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }

    public String getSymbol() { return symbol; }
    
    public double getPrice() { return price; }

    public void setPrice(double newPrice) {
        this.price = newPrice;
        notifyObservers();
    }

    public abstract boolean isTradable(LocalDateTime transactionTime);

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this.symbol, this.price);
        }
    }

    @Override
    public String toString() {
        return symbol + " ($" + price + ")";
    }
}