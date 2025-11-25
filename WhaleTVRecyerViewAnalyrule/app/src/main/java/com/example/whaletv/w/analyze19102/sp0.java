package com.example.whaletv.w.analyze19102;

import android.text.TextUtils;

public class sp0 {
    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2) {
        if (str == null || str2 == null || str2.length() > str.length()) {
            return false;
        }
        return str.substring(0, str2.length()).equalsIgnoreCase(str2);
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str) {
        return str == null || str.length() == 0 || str.trim().length() == 0;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str) {
        if (!TextUtils.isEmpty(str)) {
            String trim = str.trim();
            if (trim.startsWith("{") && trim.endsWith("}")) {
                return true;
            }
            if (trim.startsWith("[") && trim.endsWith("]")) {
                return true;
            }
        }
        return false;
    }

}
