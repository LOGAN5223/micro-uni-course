package org.example.educationserviceregistry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EducationServiceRegistryApplication {

    public static void main(String[] args) {
        SpringApplication.run(EducationServiceRegistryApplication.class, args);
    }

}
