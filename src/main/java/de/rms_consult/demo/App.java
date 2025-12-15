package de.rms_consult.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "de.rms_consult") // underscore in package segment
public class App {
    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }
}
