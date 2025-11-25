package me.tvspark.utils;

import android.content.Context;
import java.io.InputStream;

/* loaded from: classes.dex */
public class FileUtil {
    public static String Kkkkkkkk(String str) {
        return str.lastIndexOf(".") <= 0 ? "" : str.substring(str.lastIndexOf(".") + 1);
    }

    public static byte[] Kkkkkkk(String str) {
        byte[] bArr = null;
        try {
            if (str.length() <= 0) {
                return null;
            }
            try {
                InputStream open = AppUtils.getAppContext().getAssets().open(str);
                byte[] bArr2 = new byte[open.available()];
                try {
                    open.read(bArr2);
                    open.close();
                    return bArr2;
                } catch (Exception e) {
                    e = e;
                    bArr = bArr2;
                    e.printStackTrace();
                    return bArr;
                } catch (Throwable unused) {
                    bArr = bArr2;
                    return bArr;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable unused2) {
        }
    }

    public static boolean Wwwwwwwwwwwwww(Context context, String str) {
        return context.deleteFile(str);
    }
}
