package me.tvspark.utils.sniffer;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import com.qihoo.jiagutracker.Config;
import com.tencent.sonic.sdk.SonicDiffDataCallback;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class SonicJavaScriptInterface {
    private final SonicSessionClientImpl Kq;
    private final Intent intent;

    public SonicJavaScriptInterface(SonicSessionClientImpl sonicSessionClientImpl, Intent intent) {
        this.Kq = sonicSessionClientImpl;
        this.intent = intent;
    }

    @JavascriptInterface
    public void getDiffData() {
        getDiffData2("getDiffDataCallback");
    }

    @JavascriptInterface
    public void getDiffData2(final String str) {
        if (this.Kq != null) {
            this.Kq.getDiffData(new SonicDiffDataCallback() { // from class: me.tvspark.utils.sniffer.SonicJavaScriptInterface.1
                @Override // com.tencent.sonic.sdk.SonicDiffDataCallback
                public void callback(final String str2) {
                    Runnable runnable = new Runnable() { // from class: me.tvspark.utils.sniffer.SonicJavaScriptInterface.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            SonicJavaScriptInterface.this.Kq.Kv.loadUrl("javascript:" + str + "('" + SonicJavaScriptInterface.Illllllllllllllllll(str2) + "')");
                        }
                    };
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        runnable.run();
                    } else {
                        new Handler(Looper.getMainLooper()).post(runnable);
                    }
                }
            });
        }
    }

    @JavascriptInterface
    public String getPerformance() {
        long longExtra = this.intent.getLongExtra("clickTime", -1L);
        long longExtra2 = this.intent.getLongExtra("loadUrlTime", -1L);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clickTime", longExtra);
            jSONObject.put("loadUrlTime", longExtra2);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    static /* synthetic */ String Illllllllllllllllll(String str) {
        if (str == null) {
            return Config.EMPTY_STRING;
        }
        StringBuilder sb = new StringBuilder(1024);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == '\"' || charAt == '/' || charAt == '\\') {
                sb.append('\\');
                sb.append(charAt);
            } else {
                switch (charAt) {
                    case '\b':
                        sb.append("\\b");
                        continue;
                    case '\t':
                        sb.append("\\t");
                        continue;
                    case '\n':
                        sb.append("\\n");
                        continue;
                    default:
                        switch (charAt) {
                            case '\f':
                                sb.append("\\f");
                                continue;
                            case '\r':
                                sb.append("\\r");
                                continue;
                            default:
                                if (charAt > 31) {
                                    sb.append(charAt);
                                    break;
                                } else {
                                    sb.append(String.format("\\u%04x", Integer.valueOf(charAt)));
                                    continue;
                                    continue;
                                }
                        }
                }
            }
        }
        return sb.toString();
    }
}
