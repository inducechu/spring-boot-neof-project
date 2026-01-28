package com.alekseev_artemiy_java.calculator.service;

import java.time.LocalDate;

public interface HolidayService {

  boolean isHoliday(LocalDate date);

  String getHolidayName(LocalDate date);
}
