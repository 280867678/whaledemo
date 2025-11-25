package me.tvspark.utils.wifitransfer;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class Defaults {
    public static Map<String, String> KK = new HashMap<String, String>() { // from class: me.tvspark.utils.wifitransfer.Defaults.1
        {
            put("htm", "text/html");
            put("html", "text/html");
            put("xml", "text/xml");
            put("txt", "text/plain");
            put("json", "text/plain");
            put("css", "text/css");
            put("ico", "image/x-icon");
            put("png", "image/png");
            put("gif", "image/gif");
            put("jpg", "image/jpg");
            put("jpeg", "image/jpeg");
            put("zip", "application/zip");
            put("rar", "application/rar");
            put("js", "text/javascript");
        }
    };

    public static int getPort() {
        return 8099;
    }
}
