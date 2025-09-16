package com.cookieclicker.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class CookieclickerApplication {

	public static void main(String[] args) {
		SpringApplication.run(CookieclickerApplication.class, args);
	}

    @GetMapping("/")
    public String home() {
        return "Welcome to Cookie Clicker Backend!";
    }

    @GetMapping("/api/helloworld")
    public String helloWorld(){
        return "Hello World";
    }

}
