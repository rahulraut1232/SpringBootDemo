package Controllers;

import interfaces.Account;
import org.springframework.stereotype.Component;

public class Trader implements Account {

    private String name;
    @Override
    public void Deposit(double amount) {

    }

    public void TradeUSD(String currency, double amount) {
        System.out.println("Trade in USD :"+currency+" and amount "+amount);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
