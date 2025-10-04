package Controllers;

import interfaces.Account;
import org.springframework.stereotype.Component;

@Component
public class User implements Account {
    public void addUser(){
        System.out.println("User added successfully");
    }

    @Override
    public void Deposit(double amount) {

    }

    public static interface Account {
        void accountNo();
    }
}
