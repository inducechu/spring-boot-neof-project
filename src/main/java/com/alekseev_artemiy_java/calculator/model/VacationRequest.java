package com.alekseev_artemiy_java.calculator.model;

import java.time.LocalDate;

public class VacationRequest {
  private Double averageSalary;
  private Integer vacationDays;
  private LocalDate vacationStartDate;

  public VacationRequest() {
  }

  public VacationRequest(Double averageSalary, Integer vacationDays) {
    this.averageSalary = averageSalary;
    this.vacationDays = vacationDays;
  }

  public VacationRequest(Double averageSalary, Integer vacationDays, LocalDate vacationStartDate) {
    this.averageSalary = averageSalary;
    this.vacationDays = vacationDays;
    this.vacationStartDate = vacationStartDate;
  }

  public Double getAverageSalary() {
    return averageSalary;
  }

  public void setAverageSalary(Double averageSalary) {
    this.averageSalary = averageSalary;
  }

  public Integer getVacationDays() {
    return vacationDays;
  }

  public void setVacationDays(Integer vacationDays) {
    this.vacationDays = vacationDays;
  }

  public LocalDate getVacationStartDate() {
    return vacationStartDate;
  }

  public void setVacationStartDate(LocalDate vacationStartDate) {
    this.vacationStartDate = vacationStartDate;
  }
}
