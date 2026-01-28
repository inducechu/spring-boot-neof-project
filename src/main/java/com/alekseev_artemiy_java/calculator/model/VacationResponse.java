package com.alekseev_artemiy_java.calculator.model;

public class VacationResponse {
  private Double vacationPay;
  private String message;

  public VacationResponse() {
  }

  public VacationResponse(Double vacationPay) {
    this.vacationPay = vacationPay;
  }

  public VacationResponse(Double vacationPay, String message) {
    this.vacationPay = vacationPay;
    this.message = message;
  }

  public Double getVacationPay() {
    return vacationPay;
  }

  public void setVacationPay(Double vacationPay) {
    this.vacationPay = vacationPay;
  }

  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }
}
