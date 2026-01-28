package com.alekseev_artemiy_java.calculator.service;

import com.alekseev_artemiy_java.calculator.model.VacationRequest;
import com.alekseev_artemiy_java.calculator.model.VacationResponse;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;

@Service
public class VacationCalculatorServiceImpl implements VacationCalculatorService {

  private static final double AVERAGE_DAYS_IN_MONTH = 29.3;

  private final HolidayService holidayService;

  public VacationCalculatorServiceImpl(HolidayService holidayService) {
    this.holidayService = holidayService;
  }

  @Override
  public VacationResponse calculateVacationPay(VacationRequest request) {
    validateRequest(request);

    double vacationPay;

    if (request.getVacationStartDate() != null) {
      int actualVacationDays = calculateActualVacationDays(
          request.getVacationStartDate(),
          request.getVacationDays());
      vacationPay = calculatePay(request.getAverageSalary(), actualVacationDays);

      return new VacationResponse(
          vacationPay,
          String.format("Расчет с учетом выходных и праздников. Фактических дней отпуска: %d", actualVacationDays));
    } else {
      vacationPay = calculatePay(request.getAverageSalary(), request.getVacationDays());
      return new VacationResponse(vacationPay);
    }
  }

  double calculatePay(Double averageSalary, Integer vacationDays) {
    return (averageSalary / AVERAGE_DAYS_IN_MONTH) * vacationDays;
  }

  public int calculateActualVacationDays(LocalDate startDate, int requestedDays) {
    int actualDays = 0;
    LocalDate currentDate = startDate;

    for (int i = 0; i < requestedDays; i++) {
      DayOfWeek dayOfWeek = currentDate.getDayOfWeek();
      boolean isWeekend = dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY;

      if (!isWeekend && !holidayService.isHoliday(currentDate)) {
        actualDays++;
      }
      currentDate = currentDate.plusDays(1);
    }

    return actualDays;
  }

  private void validateRequest(VacationRequest request) {
    if (request.getAverageSalary() == null || request.getAverageSalary() <= 0) {
      throw new IllegalArgumentException("Средняя зарплата должна быть положительным числом");
    }

    if (request.getVacationDays() == null || request.getVacationDays() <= 0) {
      throw new IllegalArgumentException("Количество дней отпуска должно быть положительным числом");
    }

    if (request.getVacationStartDate() != null && request.getVacationStartDate().isBefore(LocalDate.now())) {
      throw new IllegalArgumentException("Дата начала отпуска не может быть в прошлом");
    }
  }
}
