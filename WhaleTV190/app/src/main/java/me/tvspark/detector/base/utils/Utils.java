package me.tvspark.detector.base.utils;

import java.io.UnsupportedEncodingException;
import java.util.Collection;

/* loaded from: classes.dex */
public class Utils {
    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection<?> collection) {
        return collection == null || collection.size() <= 0;
    }

    public static <T> boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(T[] tArr) {
        return tArr == null || tArr.length <= 0;
    }

    public static boolean isEmpty(CharSequence charSequence) {
        return charSequence == null || charSequence.length() <= 0;
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwww(byte[] bArr) {
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static String Kkkkkkkkkkkkkkkkkkkkkkkk(String str) {
        try {
            return new String(str.getBytes("UTF-8"), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }
}
