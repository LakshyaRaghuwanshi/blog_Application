package com.spring_project.blog_Application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class BlogApplication {

	public static void main(String[] args) {
        // Fix timezone for PostgreSQL
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));

        SpringApplication.run(BlogApplication.class, args);
	}

}
