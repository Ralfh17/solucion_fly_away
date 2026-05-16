package com.example.flyawaytravelsolution;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class FlyAwayTravelSolutionApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlyAwayTravelSolutionApplication.class, args);
    }

}
