package me.tvspark.utils;

import android.text.TextUtils;

/* loaded from: classes.dex */
public class FormatWebText {
    public static String Kkkkkk(String str) {
        if (str == null) {
            return null;
        }
        return str.replace("\r", "").replace("\n", "").replace("\t", "").replace("&nbsp;", "").replaceAll("\\s", " ").trim();
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwww(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        if (!TextUtils.isEmpty(str)) {
            str2 = str2.replace(str, "");
        }
        return str2.toLowerCase().replace("会员版", "").replace("会员", "").replace("未删减版", "").replace("未删减", "").replace("hdtv版", "").replace("hdtv", "").replace("dvd版", "").replace("dvd", "").replace("vip", "").replace("更新", "").trim().toUpperCase();
    }
}
