package trading.command;

import java.util.ArrayList;
import java.util.List;

public class Broker {
    private List<Order> history = new ArrayList<>();

    public void placeOrder(Order order) {
        order.execute();
        history.add(order); 
    }

    public void showHistory() {
        System.out.println("\n=== TRANSACTION HISTORY ===");
        for (Order order : history) {
            System.out.println(order.getOrderDetails());
        }
        System.out.println("===========================\n");
    }
}