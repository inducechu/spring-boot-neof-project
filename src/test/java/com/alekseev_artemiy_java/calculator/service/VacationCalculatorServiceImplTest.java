package com.alekseev_artemiy_java.calculator.service;

import com.alekseev_artemiy_java.calculator.model.VacationRequest;
import com.alekseev_artemiy_java.calculator.model.VacationResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;

@ExtendWith(MockitoExtension.class)
class VacationCalculatorServiceImplTest {

  @Mock
  private HolidayService holidayService;

  @InjectMocks
  private VacationCalculatorServiceImpl vacationCalculatorService;

  @Test
  void calculateVacationPay_ShouldCalculateCorrectly_WhenValidRequestWithoutDate() {
    VacationRequest request = new VacationRequest(50000.0, 14);

    VacationResponse response = vacationCalculatorService.calculateVacationPay(request);

    assertNotNull(response);
    assertEquals(50000.0 / 29.3 * 14, response.getVacationPay(), 0.01);
    assertNull(response.getMessage());
  }

  @Test
  void calculateVacationPay_ShouldCalculateCorrectly_WhenValidRequestWithDate() {
    LocalDate startDate = LocalDate.of(2026, 6, 2);
    VacationRequest request = new VacationRequest(50000.0, 14, startDate);

    lenient().when(holidayService.isHoliday(any(LocalDate.class))).thenReturn(false);

    VacationResponse response = vacationCalculatorService.calculateVacationPay(request);

    assertNotNull(response);
    assertEquals(50000.0 / 29.3 * 10, response.getVacationPay(), 0.01);
    assertNotNull(response.getMessage());
    assertTrue(response.getMessage().contains("Фактических дней отпуска: 10"));
  }

  @Test
  void calculateVacationPay_ShouldThrowException_WhenNegativeSalary() {
    VacationRequest request = new VacationRequest(-1000.0, 14);

    IllegalArgumentException exception = assertThrows(
        IllegalArgumentException.class,
        () -> vacationCalculatorService.calculateVacationPay(request));

    assertEquals("Средняя зарплата должна быть положительным числом", exception.getMessage());
  }

  @Test
  void calculateVacationPay_ShouldThrowException_WhenNegativeVacationDays() {
    VacationRequest request = new VacationRequest(50000.0, -5);

    IllegalArgumentException exception = assertThrows(
        IllegalArgumentException.class,
        () -> vacationCalculatorService.calculateVacationPay(request));

    assertEquals("Количество дней отпуска должно быть положительным числом", exception.getMessage());
  }

  @Test
  void calculateVacationPay_ShouldThrowException_WhenStartDateInPast() {
    LocalDate pastDate = LocalDate.now().minusDays(1);
    VacationRequest request = new VacationRequest(50000.0, 14, pastDate);

    IllegalArgumentException exception = assertThrows(
        IllegalArgumentException.class,
        () -> vacationCalculatorService.calculateVacationPay(request));

    assertEquals("Дата начала отпуска не может быть в прошлом", exception.getMessage());
  }
}
