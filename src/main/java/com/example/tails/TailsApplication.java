package com.example.tails;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;

@ServletComponentScan
@SpringBootApplication
public class TailsApplication {

    public static void main(String[] args) {
        SpringApplication.run(TailsApplication.class, args);
    }

}
