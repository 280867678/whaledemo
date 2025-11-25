package com.example.whaletv.model;

import android.text.TextUtils;

public class ao0 {

    public static boolean SSSw(String str, String str2) {
        if (str == null || str2 == null || str2.length() > str.length()) {
            return false;
        }
        return str.substring(0, str2.length()).equalsIgnoreCase(str2);
    }

    public static boolean XXX(String str) {
        return str == null || str.length() == 0 || str.trim().length() == 0;
    }

    public static String SSSww(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replaceAll("(?i)<(br[\\s/]*|/?p[^>]*|/?div[^>]*)>", "\n").replaceAll("</?[a-zA-Z][^>]*>", "").replaceAll("\\s*\\n+\\s*", "\n　　").replaceAll("^[\\n\\s]+", "　　").replaceAll("[\\n\\s]+$", "");
    }

    public static boolean ZZZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            String trim = str.trim();
            if (!trim.startsWith("{") || !trim.endsWith("}")) {
                return trim.startsWith("[") && trim.endsWith("]");
            }
            return true;
        }
        return false;
    }


}
