package com.process.sh4re;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
//@EnableJpaAuditing
public class Sh4reV3Application {

    public static void main(String[] args) {
        SpringApplication.run(Sh4reV3Application.class, args);
    }

}
