package trading.models;

import java.time.DayOfWeek;
import java.time.LocalDateTime;

public class Stock extends Asset {
    public Stock(String symbol, double price) {
        super(symbol, price);
    }

    @Override
    public boolean isTradable(LocalDateTime transactionTime) {
        DayOfWeek day = transactionTime.getDayOfWeek();
        int hour = transactionTime.getHour();

        boolean isWeekend = (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY);
        boolean isWorkingHours = (hour >= 9 && hour < 18);

        return !isWeekend && isWorkingHours;
    }
}