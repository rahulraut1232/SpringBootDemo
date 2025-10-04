package org.example;

import Controllers.BeanConfig;
import Controllers.ShopingCart;
import Controllers.Trader;
import Controllers.User;
import interfaces.Account;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");

//        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
//        User user = context.getBean("user", User.class);
//        user.addUser();
//
//        Trader trader = context.getBean("trader", Trader.class);
//        trader.TradeUSD("USD",120.2);
        ApplicationContext context = new AnnotationConfigApplicationContext(BeanConfig.class);
        Account acc = context.getBean(Trader.class);

         ShopingCart shopingCart = context.getBean(ShopingCart.class);
         shopingCart.shpingCart();


    }
}