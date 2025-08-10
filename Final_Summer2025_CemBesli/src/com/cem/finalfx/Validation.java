package com.cem.finalfx;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.regex.Pattern;

public class Validation {
    private static final Pattern NAME = Pattern.compile("^[A-Za-z ]{1,50}$");
    private static final Pattern CONTACT10 = Pattern.compile("^\\d{10}$");
    private static final Pattern SALARY = Pattern.compile("^\\d{1,8}(\\.\\d{1,2})?$");

    public static String checkFullName(String s) {
        if (s == null || s.isBlank()) return "Full name is required.";
        if (!NAME.matcher(s.trim()).matches()) return "Full name: letters/spaces, max 50.";
        return null;
    }

    public static String checkContact(String s) {
        if (s == null || !CONTACT10.matcher(s).matches()) return "Contact number must be exactly 10 digits.";
        return null;
    }

    public static String checkEducation(String s) {
        if (s == null) return "Select highest education.";
        return switch (s) {
            case "Masters", "Bachelors", "College Diploma" -> null;
            default -> "Invalid education value.";
        };
    }

    public static String checkDate(LocalDate d) {
        if (d == null) return "Date is required.";
        return null;
    }

    public static String checkSalary(String s) {
        if (s == null || s.isBlank()) return "Salary is required.";
        if (!SALARY.matcher(s.trim()).matches()) return "Salary: up to 8 digits + optional .00";
        try { new BigDecimal(s); } catch (Exception e) { return "Salary must be numeric."; }
        return null;
    }
}
