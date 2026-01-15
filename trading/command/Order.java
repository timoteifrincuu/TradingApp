package trading.command;

public interface Order {
    void execute();
    String getOrderDetails(); 
}