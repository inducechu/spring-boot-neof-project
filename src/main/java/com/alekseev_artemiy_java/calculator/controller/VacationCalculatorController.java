package com.alekseev_artemiy_java.calculator.controller;

import com.alekseev_artemiy_java.calculator.model.VacationRequest;
import com.alekseev_artemiy_java.calculator.model.VacationResponse;
import com.alekseev_artemiy_java.calculator.service.VacationCalculatorService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1")
public class VacationCalculatorController {

  private final VacationCalculatorService vacationCalculatorService;

  public VacationCalculatorController(VacationCalculatorService vacationCalculatorService) {
    this.vacationCalculatorService = vacationCalculatorService;
  }

  @GetMapping("/calculate")
  public ResponseEntity<VacationResponse> calculateVacationPay(
      @RequestParam(value = "averageSalary", required = true) Double averageSalary,
      @RequestParam(value = "vacationDays", required = true) Integer vacationDays,
      @RequestParam(value = "startDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate) {

    VacationRequest request = new VacationRequest(averageSalary, vacationDays, startDate);
    VacationResponse response = vacationCalculatorService.calculateVacationPay(request);

    return ResponseEntity.ok(response);
  }

  @PostMapping("/calculate")
  public ResponseEntity<VacationResponse> calculateVacationPay(@RequestBody VacationRequest request) {
    VacationResponse response = vacationCalculatorService.calculateVacationPay(request);
    return ResponseEntity.ok(response);
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException ex) {
    return ResponseEntity
        .status(HttpStatus.BAD_REQUEST)
        .body("Ошибка запроса: " + ex.getMessage());
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<String> handleGeneralException(Exception ex) {
    return ResponseEntity
        .status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body("Внутренняя ошибка сервера: " + ex.getMessage());
  }
}