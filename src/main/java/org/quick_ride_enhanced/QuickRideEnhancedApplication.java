package org.quick_ride_enhanced;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication
@EnableScheduling
public class QuickRideEnhancedApplication {

    public static void main(String[] args) {
        SpringApplication.run(QuickRideEnhancedApplication.class, args);
    }

}
