package pe.qrk.shared.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtil {

    private DateUtil() {
    }

    public static final String FORMAT_dd_MM_yyyy = "dd-MM-yyyy";
    public static final String FORMAT_HH_mm_ss = "HH:mm:ss";
    public static final String FORMAT_dd_MM_yyyy_HH_mm_ss = "dd-MM-yyyy HH:mm:ss";

    public static String format(LocalDateTime dateTime, String format) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        return dateTime.format(formatter);
    }

}
