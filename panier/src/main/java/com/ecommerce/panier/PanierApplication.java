package com.ecommerce.panier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients(basePackages = "com.ecommerce.panier.Client")
@SpringBootApplication
public class PanierApplication {

    public static void main(String[] args) {
        SpringApplication.run(PanierApplication.class, args);
    }

}
