package com.ecommerce.paiment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.ecommerce.paiment.Client")
public class PaimentApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaimentApplication.class, args);
    }

}
