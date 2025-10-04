package Controllers;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "java")
public class BeanConfig {
    @Bean
    public Trader trader(){
        return new Trader();
    };
    @Bean
    public ShopingCart shopingCart(){
        return new ShopingCart();
    }
}
