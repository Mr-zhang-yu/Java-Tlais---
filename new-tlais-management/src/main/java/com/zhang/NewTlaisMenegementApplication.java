package com.zhang;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@ServletComponentScan
@SpringBootApplication
public class NewTlaisMenegementApplication {

    public static void main(String[] args) {
        SpringApplication.run(NewTlaisMenegementApplication.class, args);
    }

}
