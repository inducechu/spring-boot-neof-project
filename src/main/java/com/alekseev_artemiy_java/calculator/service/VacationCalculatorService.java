package com.alekseev_artemiy_java.calculator.service;

import com.alekseev_artemiy_java.calculator.model.VacationRequest;
import com.alekseev_artemiy_java.calculator.model.VacationResponse;

public interface VacationCalculatorService {

  VacationResponse calculateVacationPay(VacationRequest request);
}
