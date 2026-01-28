package com.alekseev_artemiy_java.calculator.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Service
public class RussianHolidayService implements HolidayService {

  private final Set<LocalDate> holidaysCache = new HashSet<>();

  public RussianHolidayService() {
    initializeHolidays();
  }

  @Override
  public boolean isHoliday(LocalDate date) {
    return holidaysCache.contains(date);
  }

  @Override
  public String getHolidayName(LocalDate date) {
    if (isHoliday(date)) {
      return getHolidayNameByDate(date);
    }
    return null;
  }

  private void initializeHolidays() {

    // Новогодние каникулы (1-11 января)
    for (int day = 1; day <= 11; day++) {
      holidaysCache.add(LocalDate.of(2024, 1, day));
    }

    // Рождество Христово (7 января)
    holidaysCache.add(LocalDate.of(2024, 1, 7));

    // День защитника Отечества (23 февраля)
    holidaysCache.add(LocalDate.of(2024, 2, 23));

    // Международный женский день (8 марта)
    holidaysCache.add(LocalDate.of(2024, 3, 8));

    // Праздник Весны и Труда (1 мая)
    holidaysCache.add(LocalDate.of(2024, 5, 1));

    // День Победы (9 мая)
    holidaysCache.add(LocalDate.of(2024, 5, 9));

    // День России (12 июня)
    holidaysCache.add(LocalDate.of(2024, 6, 12));

    // День народного единства (4 ноября)
    holidaysCache.add(LocalDate.of(2024, 11, 4));
  }

  private String getHolidayNameByDate(LocalDate date) {
    int month = date.getMonthValue();
    int day = date.getDayOfMonth();

    if (month == 1) {
      if (day == 1)
        return "Новый год";
      if (day == 7)
        return "Рождество Христово";
    } else if (month == 2 && day == 23) {
      return "День защитника Отечества";
    } else if (month == 3 && day == 8) {
      return "Международный женский день";
    } else if (month == 5) {
      if (day == 1)
        return "Праздник Весны и Труда";
      if (day == 9)
        return "День Победы";
    } else if (month == 6 && day == 12) {
      return "День России";
    } else if (month == 11 && day == 4) {
      return "День народного единства";
    }

    return "Праздничный день";
  }

  public void addHoliday(LocalDate date) {
    holidaysCache.add(date);
  }

  public void clearHolidays() {
    holidaysCache.clear();
  }
}
