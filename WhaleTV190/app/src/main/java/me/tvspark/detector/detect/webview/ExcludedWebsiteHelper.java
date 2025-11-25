package me.tvspark.detector.detect.webview;

import android.net.Uri;
import java.util.ArrayList;
import me.tvspark.detector.base.utils.Utils;

/* loaded from: classes.dex */
public class ExcludedWebsiteHelper {
    public ArrayList<String> FV = new ArrayList<>();

    public ExcludedWebsiteHelper() {
        this.FV.add("assets.tumblr.com");
        this.FV.add("cookiex.ngd.yahoo.com");
    }

    public final boolean Kkkkkkkkkkkkkkkkkkkkk(String str) {
        String host = Uri.parse(str).getHost();
        if (Utils.isEmpty(host)) {
            return false;
        }
        return this.FV.contains(host.toLowerCase());
    }
}
