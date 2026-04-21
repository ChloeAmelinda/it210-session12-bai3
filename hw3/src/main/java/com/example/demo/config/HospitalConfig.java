package com.example.demo.config;

import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "hospital")
@Getter
@Setter
public class HospitalConfig {
    private String name;
    private String hotline;

    @PostConstruct
    public void init() {
        System.out.println("name hospital: " + name);
        System.out.println("Hotline: " + hotline);
    }
}
