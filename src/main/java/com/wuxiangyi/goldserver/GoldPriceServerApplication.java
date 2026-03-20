package com.wuxiangyi.goldserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class GoldPriceServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(GoldPriceServerApplication.class, args);
    }
}
