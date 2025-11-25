package me.tvspark.detector.base.utils;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public class FileUtils {
    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            if (inputStream == null) {
                return null;
            }
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Exception unused) {
                byteArrayOutputStream = null;
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception unused2) {
                        Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("readTextFile()| error happened");
                    }
                }
                throw th;
            }
            try {
                byte[] bArr = new byte[256];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                String Wwwwwwwwwwwwwwwwwwwwwww = Utils.Wwwwwwwwwwwwwwwwwwwwwww(byteArrayOutputStream.toByteArray());
                try {
                    byteArrayOutputStream.close();
                } catch (Exception unused3) {
                    Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("readTextFile()| error happened");
                }
                return Wwwwwwwwwwwwwwwwwwwwwww;
            } catch (Exception unused4) {
                Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("readTextFile()| error happened");
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused5) {
                        Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("readTextFile()| error happened");
                    }
                }
                return null;
            }
        } catch (Throwable th2) {
//            th = th2;
        }
        return "";
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwww(Context context, String str) {
        String str2;
        if (context == null || Utils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream open = context.getAssets().open(str);
            str2 = Wwwwwwwwwwwwwwwwwwwwwwwwwww(open);
            try {
                open.close();
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
                return str2;
            }
        } catch (Exception e2) {
//            e = e2;
            str2 = "";
        }
        return str2;
    }
}
