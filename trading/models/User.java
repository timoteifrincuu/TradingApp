package trading.models;

import trading.observer.Observer;

public class User implements Observer {
    private String username;
    private Portfolio portfolio;

    public User(String username) {
        this.username = username;
        this.portfolio = new Portfolio();
    }

    public String getUsername() { return username; }
    public Portfolio getPortfolio() { return portfolio; }

    @Override
    public void update(String symbol, double newPrice) {
        System.out.println("[NOTIFICATION] Hello " + username + ", " + symbol + " price changed to $" + newPrice);
    }
}