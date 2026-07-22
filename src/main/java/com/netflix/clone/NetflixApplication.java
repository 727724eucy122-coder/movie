package com.netflix.clone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NetflixApplication {

    public static void main(String[] args) {
        SpringApplication.run(NetflixApplication.class, args);
        System.out.println("\n=======================================================");
        System.out.println(" 🎬 NETFLIX SPRING BOOT APP IS READY!");
        System.out.println(" 🌐 Streaming at: http://localhost:8080");
        System.out.println(" 🍿 AWS S3 Stream: Homelander / The Boys");
        System.out.println("=======================================================\n");
    }
}
