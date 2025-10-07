package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Registro0Application {

    public static void main(String[] args) {
        SpringApplication.run(Registro0Application.class, args);
    }
    @Bean
    public ServletRegistrationBean<Resgitro> registroServlet() {
    	return new ServletRegistrationBean<>(new Resgitro(), "/registro0/*");
    }

}


