package com.alekseev_artemiy_java.calculator.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class RussianHolidayServiceTest {

  private RussianHolidayService holidayService;

  @BeforeEach
  void setUp() {
    holidayService = new RussianHolidayService();
  }

  @Test
  void isHoliday_ShouldReturnTrue_ForNewYear() {
    assertTrue(holidayService.isHoliday(LocalDate.of(2024, 1, 1)));
    assertTrue(holidayService.isHoliday(LocalDate.of(2024, 1, 8)));
  }

  @Test
  void isHoliday_ShouldReturnTrue_ForDefenderOfTheFatherlandDay() {
    assertTrue(holidayService.isHoliday(LocalDate.of(2024, 2, 23)));
  }

  @Test
  void isHoliday_ShouldReturnTrue_ForInternationalWomensDay() {
    assertTrue(holidayService.isHoliday(LocalDate.of(2024, 3, 8)));
  }

  @Test
  void isHoliday_ShouldReturnTrue_ForLabourDay() {
    assertTrue(holidayService.isHoliday(LocalDate.of(2024, 5, 1)));
  }

  @Test
  void isHoliday_ShouldReturnTrue_ForVictoryDay() {
    assertTrue(holidayService.isHoliday(LocalDate.of(2024, 5, 9)));
  }

  @Test
  void isHoliday_ShouldReturnTrue_ForRussiaDay() {
    assertTrue(holidayService.isHoliday(LocalDate.of(2024, 6, 12)));
  }

  @Test
  void isHoliday_ShouldReturnTrue_ForUnityDay() {
    assertTrue(holidayService.isHoliday(LocalDate.of(2024, 11, 4)));
  }

  @Test
  void isHoliday_ShouldReturnFalse_ForRegularDay() {
    assertFalse(holidayService.isHoliday(LocalDate.of(2024, 1, 15)));
    assertFalse(holidayService.isHoliday(LocalDate.of(2024, 6, 15)));
  }

  @Test
  void getHolidayName_ShouldReturnCorrectName() {
    assertEquals("Новый год", holidayService.getHolidayName(LocalDate.of(2024, 1, 1)));
    assertEquals("День защитника Отечества", holidayService.getHolidayName(LocalDate.of(2024, 2, 23)));
    assertEquals("Международный женский день", holidayService.getHolidayName(LocalDate.of(2024, 3, 8)));
    assertNull(holidayService.getHolidayName(LocalDate.of(2024, 1, 15)));
  }

  @Test
  void addHoliday_ShouldWorkCorrectly() {
    LocalDate customHoliday = LocalDate.of(2024, 7, 15);

    holidayService.addHoliday(customHoliday);

    assertTrue(holidayService.isHoliday(customHoliday));
  }
}