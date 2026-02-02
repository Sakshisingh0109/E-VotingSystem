package com.smile.onlinevoting.util;

import java.util.Date;

public class DateTimeUtils {
    public static Date getCurrentDate() {
        return new Date();
    }

    public static Date getDateFromTimeMillis(Long millis) {
        if(millis == null) {
           return null;
        }
        return new Date(millis);
    }

    public static Date getDateFromTimeMillis(String millis) {
        if(millis == null) {
            return null;
        }
        try {
            Long millisInLong =  Long.parseLong(millis);
            return getDateFromTimeMillis(millisInLong);
        } catch (Exception e) {
            //System.out.println("Not a correct time millis "+ millis);
            throw new IllegalArgumentException("Not a correct time millis "+ millis);
        }
    }
}
