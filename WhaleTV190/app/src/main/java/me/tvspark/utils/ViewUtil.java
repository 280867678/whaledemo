package me.tvspark.utils;

import android.content.res.Resources;

/* loaded from: classes.dex */
public class ViewUtil {
    public static int dpToPx(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }

    public static int Kkkkkkkkkkkk(int i) {
        return (int) (i / Resources.getSystem().getDisplayMetrics().density);
    }
}
