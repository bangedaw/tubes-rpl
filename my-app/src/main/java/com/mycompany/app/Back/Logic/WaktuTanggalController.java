package com.mycompany.app.Back.Logic;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class WaktuTanggalController {
    public static String getCurrentDate() {
        LocalDate localDate = LocalDate.now();
        return localDate.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
    }

    /**
     * 
     * @return
     * format time : HH:mm:ss
     */
    public static String getCurrentTime() {
        LocalTime localTime = LocalTime.now();
        return localTime.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }
}
