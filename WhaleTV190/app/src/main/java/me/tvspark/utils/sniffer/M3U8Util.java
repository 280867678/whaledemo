package me.tvspark.utils.sniffer;

import java.io.IOException;
import java.net.URL;

/* loaded from: classes.dex */
public class M3U8Util {
    public static double Illlllllllllllllllll(String str) throws IOException {
        while (true) {
            double d = 0.0d;
            boolean z = false;
            for (String str2 : HttpRequestUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HttpRequestUtil.Illlllllllllllllllllll(str)).split("\n")) {
                String trim = str2.trim();
                if (z) {
                    if (trim.startsWith("#")) {
                        return 0.0d;
                    }
                    str = new URL(new URL(str), trim).toString();
                } else {
                    if (trim.startsWith("#")) {
                        if (trim.startsWith("#EXT-X-STREAM-INF")) {
                            z = true;
                        } else if (trim.startsWith("#EXTINF:")) {
                            int indexOf = trim.indexOf(",");
                            if (indexOf <= 8) {
                                indexOf = trim.length();
                            }
                            try {
                                d += Double.parseDouble(trim.substring(8, indexOf).trim());
                            } catch (NumberFormatException e) {
                                e.printStackTrace();
                                return 0.0d;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return d;
        }
    }
}
