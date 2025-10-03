package com.ramicode.dates;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class ExerciseSeven {
    public static void main(String[] args) {
        LocalDateTime dateTime = LocalDateTime.now();
        LocalDate localDate = LocalDate.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println(dateTime.format(dateTimeFormatter));
        System.out.println(localDate);
        LocalDate birthDate = LocalDate.of(1997, 10,15);
        System.out.println(birthDate);
        System.out.println(birthDate.plusDays(100));
        System.out.println(calculateAge(LocalDate.now(), birthDate));
    }

    private static int calculateAge(LocalDate date, LocalDate birthDate) {
        return Period.between(birthDate, date).getYears();
    }
}
