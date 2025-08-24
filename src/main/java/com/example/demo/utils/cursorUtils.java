package com.example.demo.utils;

import java.time.LocalDateTime;

public class cursorUtils {

    public static boolean isValidCursor(String cursor) {
        if (null == cursor || cursor.isEmpty())
            return false;

        try {
            LocalDateTime.parse(cursor);
        } catch (Exception ex) {
            return false;
        }

        return true;
    }

    public static LocalDateTime parseCursor(String cursor) {
        if (!isValidCursor(cursor))
            throw new IllegalArgumentException("Invalid Cursor!");

        return LocalDateTime.parse(cursor);

    }

}
