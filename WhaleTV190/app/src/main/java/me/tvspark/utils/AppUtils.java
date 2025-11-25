package me.tvspark.utils;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Proxy;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import android.widget.Toast;
import com.meituan.android.walle.WalleChannelReader;
import com.qq.e.ads.ADActivity;
import com.tencent.smtt.sdk.WebView;
import com.tencent.tinker.android.dx.instruction.Opcodes;
import java.util.List;
import me.tvspark.data.bean.ResourceParcel;
import me.tvspark.data.bean.VideoParcel;
import me.tvspark.model.WebSourceManager;
import me.tvspark.utils.SPUtils;
import me.tvspark.utils.email.EmailUtil;
import me.tvspark.R;

/* loaded from: classes.dex */
public class AppUtils {
    private static Context mContext;

    /* loaded from: classes.dex */
    public interface EmailCallback {
        void Wwwwwwwwwwwwwwwwwwwww(boolean z);

        void start();
    }

    public static int dQ() {
        return Opcodes.AND_LONG_2ADDR;
    }

    public static String dR() {
        return "1.9.0";
    }

    private AppUtils() {
        throw new UnsupportedOperationException("cannot be instantiated");
    }

    public static void init(Context context) {
        mContext = context;
    }

    public static Context getAppContext() {
        return mContext;
    }

    public static String O000(Context context) {
        String Wwwwwwwwwwwwwwwwww = WalleChannelReader.Wwwwwwwwwwwwwwwwww(context);
        return TextUtils.isEmpty(Wwwwwwwwwwwwwwwwww) ? "empty" : Wwwwwwwwwwwwwwwwww;
    }

    public static boolean O00(Context context) {
        ActivityInfo activityInfo;
        try {
            activityInfo = context.getPackageManager().getActivityInfo(new ComponentName(context, ADActivity.class), 128);
        } catch (Exception e) {
            e.printStackTrace();
            activityInfo = null;
        }
        return activityInfo == null;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity) {
        try {
            WebView webView = new WebView(activity);
            r0 = webView.getX5WebViewExtension() != null;
            webView.destroy();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return r0;
    }

    public static boolean Wwwwwwwwwwwwwwww(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            synchronized (context) {
                context.getPackageManager().getApplicationInfo(str, 16);
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String O0(android.content.Context r7) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 17
            if (r0 < r1) goto Lb
            java.lang.String r7 = com.tencent.smtt.sdk.WebSettings.getDefaultUserAgent(r7)     // Catch: java.lang.Exception -> Lb
            goto L11
        Lb:
            java.lang.String r7 = "http.agent"
            java.lang.String r7 = java.lang.System.getProperty(r7)
        L11:
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            int r1 = r7.length()
            r2 = 0
            r3 = 0
        L1c:
            if (r3 >= r1) goto L44
            char r4 = r7.charAt(r3)
            r5 = 31
            if (r4 <= r5) goto L2f
            r5 = 127(0x7f, float:1.78E-43)
            if (r4 < r5) goto L2b
            goto L2f
        L2b:
            r0.append(r4)
            goto L41
        L2f:
            java.lang.String r5 = "\\u%04x"
            r6 = 1
            java.lang.Object[] r6 = new java.lang.Object[r6]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r6[r2] = r4
            java.lang.String r4 = java.lang.String.format(r5, r6)
            r0.append(r4)
        L41:
            int r3 = r3 + 1
            goto L1c
        L44:
            java.lang.String r7 = r0.toString()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: me.tvspark.utils.AppUtils.O0(android.content.Context):java.lang.String");
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoParcel> list, List<VideoParcel> list2) {
        if (list == null && list2 == null) {
            return true;
        }
        if (list != null || list2 == null) {
            if (list == null || list2 != null) {
                if (!list.isEmpty() || list2.isEmpty()) {
                    if ((list.isEmpty() || !list2.isEmpty()) && list.size() == list2.size()) {
                        int size = list.size();
                        if (size == 1) {
                            if (list.get(0).equals(list2.get(0))) {
                                return true;
                            }
                        } else if (size == 2) {
                            if (list.get(0).equals(list2.get(0)) && list.get(1).equals(list2.get(1))) {
                                return true;
                            }
                        } else if (size > 2 && list.get(0).equals(list2.get(0)) && list.get(1).equals(list2.get(1))) {
                            int i = size - 1;
                            if (list.get(i).equals(list2.get(i))) {
                                return true;
                            }
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<ResourceParcel> list, List<ResourceParcel> list2) {
        if (list == null && list2 == null) {
            return true;
        }
        if (list != null || list2 == null) {
            if (list == null || list2 != null) {
                if (!list.isEmpty() || list2.isEmpty()) {
                    if ((list.isEmpty() || !list2.isEmpty()) && list.size() == list2.size()) {
                        int size = list.size();
                        if (size == 1) {
                            if (list.get(0).toString().equals(list2.get(0).toString())) {
                                return true;
                            }
                        } else if (size == 2) {
                            if (list.get(0).toString().equals(list2.get(0).toString()) && list.get(1).toString().equals(list2.get(1).toString())) {
                                return true;
                            }
                        } else if (size > 2 && list.get(0).toString().equals(list2.get(0).toString()) && list.get(1).toString().equals(list2.get(1).toString())) {
                            int i = size - 1;
                            if (list.get(i).toString().equals(list2.get(i).toString())) {
                                return true;
                            }
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean IIllllllll(Context context) {
        int port;
        String str;
        if (Build.VERSION.SDK_INT >= 14) {
            str = System.getProperty("http.proxyHost");
            String property = System.getProperty("http.proxyPort");
            if (property == null) {
                property = "-1";
            }
            port = Integer.parseInt(property);
        } else {
            String host = Proxy.getHost(context);
            port = Proxy.getPort(context);
            str = host;
        }
        return (TextUtils.isEmpty(str) || port == -1) ? false : true;
    }

    public static boolean dS() {
        return SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JT) == -4;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity, String str, String str2, boolean z) {
        try {
            Intent intent = new Intent("android.intent.action.SENDTO");
            intent.setData(Uri.parse(WebView.SCHEME_MAILTO + activity.getResources().getString(R.string.email)));
            intent.putExtra("android.intent.extra.SUBJECT", str);
            StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activity, z);
            if (!TextUtils.isEmpty(str2)) {
                Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.append(str2);
            }
            intent.putExtra("android.intent.extra.TEXT", Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.toString());
            activity.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(activity, "发生错误！", 1).show();
        }
    }

    public static StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity, boolean z) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("-------版本信息-------");
        sb.append("<br/>");
        sb.append("版本号：");
        sb.append("1.9.0");
        sb.append("<br/>");
        sb.append("渠道号：");
        sb.append(O000(activity));
        sb.append("<br/>");
        sb.append("X5加载：");
        sb.append(z ? "是" : "否");
        sb.append("<br/>");
        sb.append("线路号：");
        if (WebSourceManager.dg() != null) {
            sb.append(WebSourceManager.dg().getWebSourceSiteName());
        } else {
            sb.append("获取失败");
        }
        sb.append("<br/>");
        sb.append("播放模式：");
        switch (SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JL, 4)) {
            case -1:
                str = "GO_PARSE";
                break;
            case 0:
                str = "GO_PLAY_X5";
                break;
            case 1:
                str = "GO_AIRPLAY";
                break;
            case 2:
                str = "GO_THIED_PLAYER";
                break;
            case 3:
                str = "GO_PC_PLAYER";
                break;
            case 4:
            default:
                str = "GO_PLAY_KSY";
                break;
            case 5:
                str = "GO_QQ_BROWSER";
                break;
            case 6:
                str = "GO_UC_BROWSER";
                break;
        }
        sb.append(str);
        sb.append("<br/>");
        sb.append("手机型号：");
        sb.append(Build.BRAND);
        sb.append("__");
        sb.append(Build.MODEL);
        sb.append("__");
        sb.append(Build.VERSION.RELEASE);
        sb.append("<br/>");
        sb.append("<br/>");
        sb.append("-------内容如下-------");
        sb.append("<br/>");
        sb.append("<br/>");
        return sb;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final Activity activity, final String str, final String str2, final String str3, final EmailCallback emailCallback) {
        if (IIllllllll(activity)) {
            Toast.makeText(activity, "请关闭网络代理后重试", 1).show();
            return;
        }
        final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activity);
        new Thread(new Runnable() { // from class: me.tvspark.utils.AppUtils.1
            @Override // java.lang.Runnable
            public final void run() {
                if (!activity.isFinishing()) {
                    activity.runOnUiThread(new Runnable() { // from class: me.tvspark.utils.AppUtils.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            emailCallback.start();
                        }
                    });
                }
                final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = EmailUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activity, str, str2, str3, Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
                if (activity.isFinishing()) {
                    return;
                }
                activity.runOnUiThread(new Runnable() { // from class: me.tvspark.utils.AppUtils.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        emailCallback.Wwwwwwwwwwwwwwwwwwwww(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
                    }
                });
            }
        }).start();
    }

    public static String OO000000000(Context context) {
        int ipAddress;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        boolean z = true;
        if (!((connectivityManager == null || connectivityManager.getActiveNetworkInfo() == null || connectivityManager.getActiveNetworkInfo().getType() != 1) ? false : false) || (ipAddress = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getIpAddress()) == 0) {
            return null;
        }
        return (ipAddress & 255) + "." + ((ipAddress >> 8) & 255) + "." + ((ipAddress >> 16) & 255) + "." + ((ipAddress >> 24) & 255);
    }
}
