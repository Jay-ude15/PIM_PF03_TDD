package com.pim.jrgs2526;

public class MyDate {

    public static final String ERR_INVALID_YEAR = "Year value not valid";
    public static final String ERR_INVALID_MONTH = "Month value not valid";
    public static final String ERR_INVALID_DAY = "Day value not valid";
    public static final String ERR_INVALID_DATE = "Invalid date";

    private int day;
    private Months month;
    private int year;

    // Constructores
    public MyDate(int day, Months month, int year) {
        if(!isValidDay(day, month, year)){
            throw new IllegalArgumentException(ERR_INVALID_DATE);
        }
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public MyDate() {
        this.day = 3;
        this.month = Months.DECEMBER;
        this.year = 2026;
    }

    //GETTERS
    public int getDay() {
        return day;
    }

    public Months getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    //SETTERS
    public void setDay(int day) {
         if (!isValidDay(day, this.month, this.year)) {
            throw new IllegalArgumentException(ERR_INVALID_DAY);
        }

        this.day = day;
    }

    public void setMonth(Months month) {
          if (!isValidDay(this.day, month, this.year)) {
            throw new IllegalArgumentException(ERR_INVALID_MONTH);
        }

        this.month = month;
    }

    public void setYear(int year) {
         if (!isValidDay(this.day, this.month, year)) {
            throw new IllegalArgumentException(ERR_INVALID_YEAR);
        }

        this.year = year;
    }

    private boolean isValidDay(int day, Months month, int year) {

        if (month == null || day < 1) {
            return false;
        }

        int maxDays;

        switch (month) {
            case FEBRUARY:
                maxDays = isLeapYear(year) ? 29 : 28;
                break;

            case APRIL:
            case JUNE:
            case SEPTEMBER:
            case NOVEMBER:
                maxDays = 30;
                break;

            default:
                maxDays = 31;
                break;
        }

        return day <= maxDays;
    }

    public boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        }

        if (year % 100 == 0) {
            return false;
        }

        return year % 4 == 0;
    }

    public enum Months {
        JANUARY(1),
        FEBRUARY(2),
        MARCH(3),
        APRIL(4),
        MAY(5),
        JUNE(6),
        JULY(7),
        AUGUST(8),
        SEPTEMBER(9),
        OCTOBER(10),
        NOVEMBER(11),
        DECEMBER(12);

        public final int monthNumber;

        private Months(int monthNumber) {
            this.monthNumber = monthNumber;
        }

        public static Months toMonth( int monthNumber ) {
            for (Months m : values())
                if (m.monthNumber == monthNumber)
                    return m;
            return null;
        }
    }
}
