package com.alekseev_artemiy_java.calculator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CalculatorApplication {
    public static void main(String[] args) {
        SpringApplication.run(CalculatorApplication.class, args);
        System.out.println("✅ Калькулятор отпускных запущен!");
        System.out.println("📌 API доступен по адресу: http://localhost:8080");
        System.out.println("📌 Пример запроса: GET http://localhost:8080/api/v1/calculate?averageSalary=50000&vacationDays=14");
    }
}