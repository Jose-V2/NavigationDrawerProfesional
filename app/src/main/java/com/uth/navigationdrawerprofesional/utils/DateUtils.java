package com.uth.navigationdrawerprofesional.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DateUtils {
    public static String getCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("EEEE, d 'de' MMMM, yyyy", new Locale("es", "ES"));
        return sdf.format(new Date());
    }
}