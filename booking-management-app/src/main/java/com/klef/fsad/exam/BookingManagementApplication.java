package com.klef.fsad.exam;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookingManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookingManagementApplication.class, args);
        System.out.println("Booking Management Application Started Successfully!");
        System.out.println("Server is running on: http://localhost:8080");
        System.out.println("API Base URL: http://localhost:8080/api/bookings");
    }
}
