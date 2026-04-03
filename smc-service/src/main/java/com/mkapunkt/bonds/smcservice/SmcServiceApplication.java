package com.mkapunkt.bonds.smcservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class SmcServiceApplication {

  public static void main(String[] args) {
    SpringApplication.run(SmcServiceApplication.class, args);
  }
}
