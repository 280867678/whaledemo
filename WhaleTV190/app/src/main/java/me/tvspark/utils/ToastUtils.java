package me.tvspark.utils;

import android.content.Context;
import android.widget.Toast;

/* loaded from: classes.dex */
public class ToastUtils {
    public static boolean Kc = true;

    private ToastUtils() {
        throw new UnsupportedOperationException("cannot be instantiated");
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context, CharSequence charSequence) {
        if (Kc) {
            Toast.makeText(context, charSequence, 0).show();
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context, CharSequence charSequence) {
        if (Kc) {
            Toast.makeText(context, charSequence, 1).show();
        }
    }
}
