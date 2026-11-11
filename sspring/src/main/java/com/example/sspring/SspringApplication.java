package com.example.sspring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.sspring.ui;

@SpringBootApplication
@RestController
public class SspringApplication {
  public String welc = "WELCOME";
    public static void main(String[] args) {
      SpringApplication.run(SspringApplication.class, args);
    }
    @GetMapping("/hello")
    public String hello(@RequestParam(defaultValue = "World") String name) {
      return String.format("Hello %s!", name);
    }

    @GetMapping("/fck")
    public String fckYou(){
        return String.format(welc);
    }

     @GetMapping("/ui")
    public ui loadUI(){
      ui website = new ui();
      return website;
    }
}

